package gt.edu.cunoc.banking.accounts.features.statement.web;

import gt.edu.cunoc.banking.accounts.domain.MovementType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record AccountStatementResponse(Long accountId, LocalDate from, LocalDate to, List<Line> lines) {

    public record Line(OffsetDateTime occurredAt, MovementType type, BigDecimal amount, UUID transferId) {
    }
}
