package gt.edu.cunoc.banking.accounts.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

// Movimiento de una cuenta: Java puro, inmutable.
public class Movement {

    private final Long id;
    private final UUID transferId;
    private final Long accountId;
    private final MovementType type;
    private final BigDecimal amount;
    private final Instant occurredAt;

    public Movement(Long id, UUID transferId, Long accountId, MovementType type,
            BigDecimal amount, Instant occurredAt) {
        this.id = id;
        this.transferId = transferId;
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.occurredAt = occurredAt;
    }

    public static Movement debit(UUID transferId, Long accountId, BigDecimal amount, Instant occurredAt) {
        return new Movement(null, transferId, accountId, MovementType.DEBIT, amount, occurredAt);
    }

    public static Movement credit(UUID transferId, Long accountId, BigDecimal amount, Instant occurredAt) {
        return new Movement(null, transferId, accountId, MovementType.CREDIT, amount, occurredAt);
    }

    public Long getId() { return id; }
    public UUID getTransferId() { return transferId; }
    public Long getAccountId() { return accountId; }
    public MovementType getType() { return type; }
    public BigDecimal getAmount() { return amount; }
    public Instant getOccurredAt() { return occurredAt; }
}
