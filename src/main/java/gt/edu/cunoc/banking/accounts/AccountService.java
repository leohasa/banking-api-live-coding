package gt.edu.cunoc.banking.accounts;

import gt.edu.cunoc.banking.accounts.AccountDtos.AccountResponse;
import gt.edu.cunoc.banking.accounts.AccountDtos.OpenAccountRequest;
import gt.edu.cunoc.banking.accounts.application.readmodel.AccountDetails;
import gt.edu.cunoc.banking.accounts.application.port.out.IAccountQueryRepository;
import gt.edu.cunoc.banking.accounts.application.port.out.IAccountRepository;
import gt.edu.cunoc.banking.accounts.domain.Account;
import gt.edu.cunoc.banking.customers.application.ICustomerLookup;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    private final IAccountRepository accounts;
    private final IAccountQueryRepository accountQueries;
    private final ICustomerLookup customers;

    public AccountService(IAccountRepository accounts,
                          IAccountQueryRepository accountQueries,
                          ICustomerLookup customers) {
        this.accounts = accounts;
        this.accountQueries = accountQueries;
        this.customers = customers;
    }

    @Transactional
    public AccountResponse open(OpenAccountRequest request) {
        requireCustomer(request.customerId());
        Account saved = accounts.save(new Account(request.customerId(), request.type()));
        return new AccountResponse(saved.getId(), saved.getCustomerId(),
            saved.getType(), saved.getBalance());
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> listByCustomer(Long customerId) {
        requireCustomer(customerId);
        return accountQueries.findAllByCustomerId(customerId).stream()
            .map(AccountService::toResponse)
            .toList();
    }

    private void requireCustomer(Long id) {
        if (!customers.existsById(id)) {
            throw new NoSuchElementException("Cliente no encontrado");
        }
    }

    private static AccountResponse toResponse(AccountDetails account) {
        return new AccountResponse(account.id(), account.customerId(),
            account.type(), account.balance());
    }
}
