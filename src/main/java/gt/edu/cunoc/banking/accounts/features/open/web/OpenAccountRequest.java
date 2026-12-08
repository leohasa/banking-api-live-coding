package gt.edu.cunoc.banking.accounts.features.open.web;

import gt.edu.cunoc.banking.accounts.domain.AccountType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record OpenAccountRequest(
    @NotNull(message = "El cliente es obligatorio")
    @Positive(message = "El identificador del cliente debe ser positivo")
    Long customerId,

    @NotNull(message = "El tipo de cuenta es obligatorio")
    AccountType type
) {
}
