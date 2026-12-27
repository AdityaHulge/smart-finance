package smart_finance.dto;

import jakarta.validation.constraints.*;

public final class AuthDtos {

    private AuthDtos() {
    }

    public record RegisterRequest(

            @NotBlank
            @Size(min = 2, max = 80)
            String name,

            @NotBlank
            @Email
            @Size(max = 254)
            String email,

            @NotBlank
            @Size(min = 8, max = 72)
            String password

    ) {}

    public record LoginRequest(

            @NotBlank
            @Email
            @Size(max = 254)
            String email,

            @NotBlank
            @Size(max = 72)
            String password

    ) {}

    public record AuthResponse(
            String token,
            String name,
            String email
    ) {}

    public record RegisterResponse(
            Long id,
            String name,
            String email
    ) {}
}