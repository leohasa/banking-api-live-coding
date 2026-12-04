package gt.edu.cunoc.banking.dto;

import gt.edu.cunoc.banking.models.AccountType;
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
