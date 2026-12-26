package smart_finance.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public final class BudgetDtos {

    private BudgetDtos() {
    }

    public record BudgetRequest(

            @NotBlank
            @Size(max = 60)
            String category,

            @NotNull
            @DecimalMin("0.01")
            @Digits(integer = 13, fraction = 2)
            BigDecimal amount,

            @NotNull
            @Min(1)
            @Max(12)
            Integer month,

            @NotNull
            @Min(2000)
            @Max(2100)
            Integer year

    ) {}

    public record BudgetResponse(
            Long id,
            String category,
            BigDecimal amount,
            Integer month,
            Integer year
    ) {}
}