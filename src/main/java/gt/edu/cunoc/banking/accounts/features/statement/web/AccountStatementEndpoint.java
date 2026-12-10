package gt.edu.cunoc.banking.accounts.features.statement.web;

import gt.edu.cunoc.banking.accounts.features.statement.application.AccountStatementUseCase;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountStatementEndpoint {

    private final AccountStatementUseCase useCase;

    public AccountStatementEndpoint(AccountStatementUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/api/accounts/{id}/statement")
    public AccountStatementResponse statement(
            @PathVariable("id") @Positive(message = "El identificador debe ser positivo") Long id,
            @RequestParam("from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam("to") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return AccountStatementWebMapper.toResponse(
            useCase.handle(AccountStatementWebMapper.toQuery(id, from, to)));
    }
}
