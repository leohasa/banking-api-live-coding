package gt.edu.cunoc.banking.accounts;

import gt.edu.cunoc.banking.accounts.domain.AccountType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public final class AccountDtos {
    private AccountDtos() { }

    public record OpenAccountRequest(
        @NotNull @Positive Long customerId,
        @NotNull AccountType type
    ) { }

    public record AccountResponse(
        Long id, Long customerId, AccountType type, BigDecimal balance
    ) { }
}
