package gt.edu.cunoc.banking.accounts.features.transfer.web;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransferResponse(UUID transferId, Long sourceAccountId, BigDecimal sourceBalance,
        Long targetAccountId, BigDecimal targetBalance, BigDecimal amount, Instant occurredAt) {
}
