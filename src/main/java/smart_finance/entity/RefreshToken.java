package smart_finance.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
        name = "refresh_tokens",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_refresh_token_hash",
                        columnNames = "token_hash"
                )
        },
        indexes = {
                @Index(
                        name = "idx_refresh_token_session",
                        columnList = "session_id"
                )
        }
)
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    private RefreshSession refreshSession;

    @Column(name = "token_hash",
            nullable = false,
            updatable = false,
            length = 64)
    private String tokenHash;

    @Column(name = "created_at",
            nullable = false,
            updatable = false)
    private Instant createdAt;

    @Column(name = "consumed_at")
    private Instant consumedAt;

    protected RefreshToken() {
    }

    public RefreshToken(
            RefreshSession refreshSession,
            String tokenHash,
            Instant createdAt) {

        this.refreshSession = refreshSession;
        this.tokenHash = tokenHash;
        this.createdAt = createdAt;
    }

    public boolean isConsumed() {
        return consumedAt != null;
    }

    public void consume(Instant now) {

        if (isConsumed()) {
            throw new IllegalStateException(
                    "Refresh token already consumed");
        }

        consumedAt = now;
    }

    public Long getId() {
        return id;
    }

    public RefreshSession getRefreshSession() {
        return refreshSession;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getConsumedAt() {
        return consumedAt;
    }
}