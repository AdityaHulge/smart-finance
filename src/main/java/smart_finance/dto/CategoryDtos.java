package smart_finance.dto;

import jakarta.validation.constraints.*;

public final class CategoryDtos {

    private CategoryDtos() {
    }

    public record CategoryRequest(

            @NotBlank
            @Size(max = 60)
            String name

    ) {}

    public record CategoryResponse(
            Long id,
            String name
    ) {}
}