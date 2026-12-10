package gt.edu.cunoc.banking.accounts.features.transfer.web;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record TransferRequest(
    @NotNull(message = "La cuenta de origen es obligatoria")
    @Positive(message = "El identificador de la cuenta de origen debe ser positivo")
    Long sourceAccountId,

    @NotNull(message = "La cuenta de destino es obligatoria")
    @Positive(message = "El identificador de la cuenta de destino debe ser positivo")
    Long targetAccountId,

    @NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser mayor que cero")
    @Digits(integer = 17, fraction = 2, message = "El monto admite como máximo dos decimales")
    BigDecimal amount
) {

    // Regla de forma: depende solo de la entrada, no de datos guardados.
    @AssertTrue(message = "La cuenta de origen y la de destino deben ser distintas")
    public boolean isDifferentAccounts() {
        return sourceAccountId == null || !sourceAccountId.equals(targetAccountId);
    }
}
