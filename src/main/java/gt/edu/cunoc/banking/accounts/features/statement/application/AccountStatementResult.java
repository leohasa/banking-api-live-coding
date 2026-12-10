package gt.edu.cunoc.banking.accounts.features.statement.application;

import gt.edu.cunoc.banking.accounts.application.readmodel.StatementLine;
import java.time.LocalDate;
import java.util.List;

public record AccountStatementResult(Long accountId, LocalDate from, LocalDate to, List<StatementLine> lines) {
}
