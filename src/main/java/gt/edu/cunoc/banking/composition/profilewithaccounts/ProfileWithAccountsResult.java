package gt.edu.cunoc.banking.composition.profilewithaccounts;

import gt.edu.cunoc.banking.accounts.application.api.AccountSummary;
import gt.edu.cunoc.banking.customers.application.api.CustomerSummary;
import java.util.List;

public record ProfileWithAccountsResult(CustomerSummary customer, List<AccountSummary> accounts) {
}
