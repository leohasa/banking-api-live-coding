package gt.edu.cunoc.banking.accounts.features.statement.web;

import gt.edu.cunoc.banking.accounts.features.statement.application.AccountStatementQuery;
import gt.edu.cunoc.banking.accounts.features.statement.application.AccountStatementResult;
import java.time.LocalDate;

final class AccountStatementWebMapper {

    private AccountStatementWebMapper() { }

    static AccountStatementQuery toQuery(Long id, LocalDate from, LocalDate to) {
        return new AccountStatementQuery(id, from, to);
    }

    static AccountStatementResponse toResponse(AccountStatementResult result) {
        return new AccountStatementResponse(result.accountId(), result.from(), result.to(),
            result.lines().stream()
                .map(line -> new AccountStatementResponse.Line(line.occurredAt(), line.movementType(),
                    line.amount(), line.transferId()))
                .toList());
    }
}
