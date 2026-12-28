package smart_finance.controller;

import smart_finance.dto.AuthDtos;
import smart_finance.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthDtos.RegisterResponse register(
            @Valid @RequestBody
            AuthDtos.RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthDtos.AuthResponse login(
            @Valid @RequestBody
            AuthDtos.LoginRequest request) {

        return authService.login(request);
    }

    @GetMapping("/me")
    public AuthDtos.RegisterResponse currentUser(
            Authentication authentication) {

        return authService.currentUser(
                authentication.getName());
    }
}