package smart_finance.repository;

import smart_finance.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    List<Budget> findByUserIdAndMonthAndYear(
            Long userId, Integer month, Integer year);

    Optional<Budget> findByIdAndUserId(
            Long id, Long userId);

    Optional<Budget> findFirstByUserIdAndCategoryIgnoreCaseAndMonthAndYear(
            Long userId, String category,
            Integer month, Integer year);
}