package gt.edu.cunoc.banking.accounts.features.open.web;

import gt.edu.cunoc.banking.accounts.domain.AccountType;
import java.math.BigDecimal;

public record OpenAccountResponse(Long id, Long customerId, AccountType type, BigDecimal balance) {
}
