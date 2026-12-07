package gt.edu.cunoc.banking.accounts;

import gt.edu.cunoc.banking.accounts.AccountDtos.AccountResponse;
import gt.edu.cunoc.banking.accounts.application.readmodel.AccountDetails;
import gt.edu.cunoc.banking.accounts.application.port.out.IAccountQueryRepository;
import gt.edu.cunoc.banking.customers.application.ICustomerLookup;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    private final IAccountQueryRepository accountQueries;
    private final ICustomerLookup customers;

    public AccountService(IAccountQueryRepository accountQueries, ICustomerLookup customers) {
        this.accountQueries = accountQueries;
        this.customers = customers;
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> listByCustomer(Long customerId) {
        if (!customers.existsById(customerId)) {
            throw new NoSuchElementException("Cliente no encontrado");
        }
        return accountQueries.findAllByCustomerId(customerId).stream()
            .map(AccountService::toResponse)
            .toList();
    }

    private static AccountResponse toResponse(AccountDetails account) {
        return new AccountResponse(account.id(), account.customerId(),
            account.type(), account.balance());
    }
}
