package frandz.api_test.service;

import frandz.api_test.config.JwtService;
import frandz.api_test.dto.CurrentUserResponse;
import frandz.api_test.exception.*;
import frandz.api_test.model.RefreshToken;
import frandz.api_test.model.User;
import frandz.api_test.model.VerificationToken;
import frandz.api_test.repository.UserRepository;
import frandz.api_test.repository.VerificationTokenRepository;
import frandz.api_test.requests.LoginRequest;
import frandz.api_test.requests.SignupRequest;
import frandz.api_test.requests.TokenRefreshRequest;
import frandz.api_test.responses.AuthenticationResponse;
import frandz.api_test.responses.JwtResponse;
import frandz.api_test.responses.MessageResponse;
import frandz.api_test.responses.TokenRefreshResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Calendar;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class AuthService extends ExceptionHandling {

    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private final VerificationTokenRepository verificationTokenRepository;
    @Autowired
    private final JwtService jwtService;
    @Autowired
    private final AuthenticationManager authenticationManager;
    @Autowired
    private final RefreshTokenService refreshTokenService;

    //register
    public ResponseEntity<?> register(SignupRequest request) throws EmailExistException {
        if (userRepository.existsByUsername(request.getUsername())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken!"));
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
        }
        var newUser = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(this.passwordEncoder.encode(request.getPassword()))
                .accountNonExpired(true)
                .enable(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .build();
        this.userRepository.save(newUser);

        //generation de token pour la connexion
        var jwtToken = this.jwtService.generateToken(newUser);
        //generation random code
        String code = this.generateCode();
        //verification token
        VerificationToken verificationToken = new VerificationToken(code,newUser);
        this.verificationTokenRepository.save(verificationToken);

        //after save, send code to user
        return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
    }

    //validation token
    public AuthenticationResponse validationToken(String code) throws InvalidTokenException, ExpiredTokenException {
        //get token
        VerificationToken token = this.verificationTokenRepository.findByToken(code);
        if(token ==null)
            throw new InvalidTokenException("invalid token");
        //get user via token
        User user = token.getUser();
        //verification de la validation du token
        Calendar calendar = Calendar.getInstance();
        if( (token.getExpirationTime().getTime() - calendar.getTime().getTime()) <= 0 ){
            this.verificationTokenRepository.delete(token);
            throw new ExpiredTokenException("token expired");
        }
        //set user
        user.setEnable(true);
        this.userRepository.save(user);


        return AuthenticationResponse.builder()
                .message("email verifier")
                .user(user)
                .build();
    }

    public String generateCode() {
        Random random = new Random();
        Integer code = 100000 + random.nextInt(900000);
        return code.toString();
    }

    public ResponseEntity<?> login(LoginRequest loginRequest) {

        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        User userDetails = (User) authentication.getPrincipal();
        var token = jwtService.generateToken(userDetails);
        RefreshToken refreshToken =refreshTokenService.createRefreshToken(userDetails.getId());

        List<String> roles = userDetails.getAuthorities().stream().map(item -> item.getAuthority())
                .collect(Collectors.toList());

        return ResponseEntity.ok(new JwtResponse(token, refreshToken.getToken(), userDetails.getId(),
                userDetails.getUsername(), userDetails.getEmail(), roles, userDetails));
    }

    public ResponseEntity<?> refreshtoken(TokenRefreshRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        return refreshTokenService.findByToken(requestRefreshToken)
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {
                    String token = jwtService.generateTokenFromUsername(user.getUsername());
                    return ResponseEntity.ok(new TokenRefreshResponse(token, requestRefreshToken));
                })
                .orElseThrow(() -> new TokenRefreshException(
                        "Refresh token is not in database!"));
    }

    public ResponseEntity<?> logoutUser() {
        User userDetails = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long userId = userDetails.getId();
        refreshTokenService.deleteByUserId(userId);
        return ResponseEntity.ok(new MessageResponse("Log out successful!"));
    }

    public Object me() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof User user) {
            CurrentUserResponse response = new CurrentUserResponse(
                    user.getId(),
                    user.getEmail(),
                    user.getUsername(),
                    user.getAuthorities(),
                    user.getAvatar(),
                    user.getCreatedAt(),
                    user.getUpdatedAt(),
                    user.getEnable()
            );
            return ResponseEntity.ok(response);
        }
        return SecurityContextHolder.getContext().getAuthentication();
    }
}
