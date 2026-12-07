package gt.edu.cunoc.banking.accounts;

import gt.edu.cunoc.banking.accounts.domain.AccountType;
import java.math.BigDecimal;

public final class AccountDtos {
    private AccountDtos() { }

    public record AccountResponse(
        Long id, Long customerId, AccountType type, BigDecimal balance
    ) { }
}
