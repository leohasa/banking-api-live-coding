package gt.edu.cunoc.banking.accounts;

import gt.edu.cunoc.banking.accounts.AccountDtos.AccountResponse;
import gt.edu.cunoc.banking.accounts.AccountDtos.OpenAccountRequest;
import gt.edu.cunoc.banking.customers.infrastructure.persistence.CustomerJpaEntity;
import gt.edu.cunoc.banking.customers.infrastructure.persistence.CustomerJpaRepository;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    private final AccountRepository accounts;
    // Temporal: se reemplaza por un puerto en un paso posterior.
    private final CustomerJpaRepository customers;

    public AccountService(AccountRepository accounts, CustomerJpaRepository customers) {
        this.accounts = accounts;
        this.customers = customers;
    }

    @Transactional
    public AccountResponse open(OpenAccountRequest request) {
        CustomerJpaEntity customer = findCustomer(request.customerId());
        Account account = new Account(customer, request.type());
        return toResponse(accounts.save(account));
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> listByCustomer(Long customerId) {
        findCustomer(customerId);
        return accounts.findAllByCustomer_IdOrderByIdAsc(customerId).stream()
            .map(AccountService::toResponse)
            .toList();
    }

    private CustomerJpaEntity findCustomer(Long id) {
        return customers.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado"));
    }

    private static AccountResponse toResponse(Account account) {
        return new AccountResponse(account.getId(), account.getCustomer().getId(),
            account.getType(), account.getBalance());
    }
}
