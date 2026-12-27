package smart_finance.service;

import smart_finance.dto.AuthDtos;
import smart_finance.entity.AppUser;
import smart_finance.exception.DuplicateResourceException;
import smart_finance.repository.AppUserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            AppUserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AuthDtos.RegisterResponse register(
            AuthDtos.RegisterRequest request) {

        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {

            throw new DuplicateResourceException(
                    "Email is already registered"
            );
        }

        if (request.password()
                .getBytes(StandardCharsets.UTF_8).length > 72) {

            throw new IllegalArgumentException(
                    "Password exceeds BCrypt byte limit"
            );
        }

        String hashedPassword =
                passwordEncoder.encode(request.password());

        AppUser user = new AppUser(
                request.name().trim(),
                email,
                hashedPassword
        );

        AppUser savedUser = userRepository.saveAndFlush(user);

        return new AuthDtos.RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }
}