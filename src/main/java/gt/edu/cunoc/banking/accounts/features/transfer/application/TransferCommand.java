package gt.edu.cunoc.banking.accounts.features.transfer.application;

import java.math.BigDecimal;

public record TransferCommand(Long sourceAccountId, Long targetAccountId, BigDecimal amount) {
}
