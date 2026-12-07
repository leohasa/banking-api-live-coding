package gt.edu.cunoc.banking.accounts.features.listbycustomer.web;

import gt.edu.cunoc.banking.accounts.domain.AccountType;
import java.math.BigDecimal;

public record ListAccountsByCustomerResponse(
    Long id, Long customerId, AccountType type, BigDecimal balance
) {
}
