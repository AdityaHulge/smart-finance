package smart_finance.service;

import smart_finance.dto.AuthDtos;
import smart_finance.entity.AppUser;
import smart_finance.exception.DuplicateResourceException;
import smart_finance.repository.AppUserRepository;
import smart_finance.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthDtos.RegisterResponse register(
            AuthDtos.RegisterRequest request) {

        String email = normalizeEmail(request.email());

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException(
                    "Email is already registered");
        }

        validatePasswordLength(request.password());

        AppUser user = new AppUser(
                request.name().trim(),
                email,
                passwordEncoder.encode(request.password())
        );

        AppUser savedUser = userRepository.saveAndFlush(user);

        return new AuthDtos.RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    @Transactional(readOnly = true)
    public AuthDtos.AuthResponse login(
            AuthDtos.LoginRequest request) {

        String email = normalizeEmail(request.email());

        validatePasswordLength(request.password());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        email,
                        request.password()
                )
        );

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "Invalid email or password"));

        String token = jwtService.generateToken(email);

        return new AuthDtos.AuthResponse(
                token,
                user.getName(),
                user.getEmail()
        );
    }

    @Transactional(readOnly = true)
    public AuthDtos.RegisterResponse currentUser(String email) {

        AppUser user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "User not found"));

        return new AuthDtos.RegisterResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    private String normalizeEmail(String email) {

        return email.trim().toLowerCase(Locale.ROOT);
    }

    private void validatePasswordLength(String password) {

        if (password.getBytes(
                StandardCharsets.UTF_8).length > 72) {

            throw new IllegalArgumentException(
                    "Password exceeds BCrypt byte limit");
        }
    }
}