package frandz.api_test.controller.userController;


import frandz.api_test.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/dynamic")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class HomeController {
    private final AuthService authService;

    @GetMapping("/")
    public String home(){
        return "hello world";
    }


    @PostMapping("/me")
    public ResponseEntity<?> me(){
        return ResponseEntity.ok(this.authService.me());
    }

}
