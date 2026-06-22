package ge.ibsu.school.security.controller;
import ge.ibsu.school.dto.AuthResponse;
import ge.ibsu.school.dto.LoginRequest;
import ge.ibsu.school.dto.RegisterRequest;
import ge.ibsu.school.security.services.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
