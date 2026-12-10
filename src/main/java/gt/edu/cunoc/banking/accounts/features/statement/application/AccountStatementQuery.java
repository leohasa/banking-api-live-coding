package gt.edu.cunoc.banking.accounts.features.statement.application;

import java.time.LocalDate;

public record AccountStatementQuery(Long accountId, LocalDate from, LocalDate to) {
}
