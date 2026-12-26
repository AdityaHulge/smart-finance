package smart_finance.repository;

import smart_finance.entity.ExpenseTransaction;
import smart_finance.entity.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository
        extends JpaRepository<ExpenseTransaction, Long> {

    List<ExpenseTransaction>
    findByUserIdOrderByTransactionDateDesc(Long userId);

    List<ExpenseTransaction>
    findByUserIdAndTypeOrderByTransactionDateDesc(
            Long userId, TransactionType type);

    List<ExpenseTransaction>
    findByUserIdAndTransactionDateBetweenOrderByTransactionDateDesc(
            Long userId, LocalDate from, LocalDate to);

    List<ExpenseTransaction>
    findByUserIdAndTypeAndTransactionDateBetweenOrderByTransactionDateDesc(
            Long userId, TransactionType type,
            LocalDate from, LocalDate to);

    Optional<ExpenseTransaction>
    findByIdAndUserId(Long id, Long userId);
}