package smart_finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import smart_finance.entity.RefreshToken;

import java.util.Optional;

public interface RefreshTokenRepository
        extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByTokenHash(
            String tokenHash);

    @Query("""
        SELECT t.refreshSession.id
        FROM RefreshToken t
        WHERE t.tokenHash = :tokenHash
        """)
    Optional<Long> findSessionIdByTokenHash(
            @Param("tokenHash") String tokenHash);
}