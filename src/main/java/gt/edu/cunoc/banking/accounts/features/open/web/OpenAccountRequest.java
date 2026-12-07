package gt.edu.cunoc.banking.accounts.features.open.web;

import gt.edu.cunoc.banking.accounts.domain.AccountType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OpenAccountRequest(
    @NotNull @Positive Long customerId,
    @NotNull AccountType type
) {
}
