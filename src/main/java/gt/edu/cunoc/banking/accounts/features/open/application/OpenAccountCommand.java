package gt.edu.cunoc.banking.accounts.features.open.application;

import gt.edu.cunoc.banking.accounts.domain.AccountType;

public record OpenAccountCommand(Long customerId, AccountType type) {
}
