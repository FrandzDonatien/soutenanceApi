package frandz.api_test.controller.authController;

import frandz.api_test.exception.EmailExistException;
import frandz.api_test.exception.ExpiredTokenException;
import frandz.api_test.exception.InvalidTokenException;
import frandz.api_test.requests.LoginRequest;
import frandz.api_test.requests.RegisterRequest;
import frandz.api_test.requests.SignupRequest;
import frandz.api_test.requests.TokenRefreshRequest;
import frandz.api_test.responses.AuthenticationResponse;
import frandz.api_test.service.AuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import static frandz.api_test.constant.SecurityConstant.APP_BASE_URL;

@AllArgsConstructor
@RestController
@RequestMapping(value ="/api/v1/auth/")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthenticationController {

    private final AuthService authService;

    //register
    @PostMapping("register")
    public ResponseEntity<?> register(@RequestBody SignupRequest request) throws EmailExistException {
        return ResponseEntity.ok(this.authService.register(request));
    }

    //verification email
    @GetMapping("verification-token/{token}")
    public ResponseEntity<AuthenticationResponse> verificationToken(@PathVariable("token") String token) throws InvalidTokenException, ExpiredTokenException
    {
        return ResponseEntity.ok(this.authService.validationToken(token));
    }

    //login
    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(this.authService.login(loginRequest));
    }

    @PostMapping("/refreshtoken")
    public ResponseEntity<?> refreshtoken(@Valid @RequestBody TokenRefreshRequest request) {
        return ResponseEntity.ok(this.authService.refreshtoken(request));
    }

    @PostMapping("/signout")
    public ResponseEntity<?> logoutUser() {
        return ResponseEntity.ok(this.authService.logoutUser());
    }

    /*
    @PostMapping("/me")
    public ResponseEntity<?> me(){
        return ResponseEntity.ok(this.authService.me());
    }
     */
}
