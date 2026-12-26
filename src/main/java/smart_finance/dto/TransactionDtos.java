package smart_finance.dto;

import smart_finance.entity.TransactionType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class TransactionDtos {

    private TransactionDtos() {
    }

    public record TransactionRequest(

            @NotBlank
            @Size(max = 120)
            String title,

            @NotNull
            @DecimalMin("0.01")
            @Digits(integer = 13, fraction = 2)
            BigDecimal amount,

            @NotNull
            TransactionType type,

            @NotBlank
            @Size(max = 60)
            String category,

            @Size(max = 500)
            String description,

            @NotNull
            LocalDate transactionDate

    ) {}

    public record TransactionResponse(
            Long id,
            String title,
            BigDecimal amount,
            TransactionType type,
            String category,
            String description,
            LocalDate transactionDate
    ) {}
}