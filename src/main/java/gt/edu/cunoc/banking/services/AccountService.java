package gt.edu.cunoc.banking.services;

import gt.edu.cunoc.banking.dto.AccountDtos.AccountResponse;
import gt.edu.cunoc.banking.dto.AccountDtos.OpenAccountRequest;
import gt.edu.cunoc.banking.models.Account;
import gt.edu.cunoc.banking.models.Customer;
import gt.edu.cunoc.banking.repositories.AccountRepository;
import gt.edu.cunoc.banking.repositories.CustomerRepository;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {
    private final AccountRepository accounts;
    private final CustomerRepository customers;

    public AccountService(AccountRepository accounts, CustomerRepository customers) {
        this.accounts = accounts;
        this.customers = customers;
    }

    @Transactional
    public AccountResponse open(OpenAccountRequest request) {
        Customer customer = findCustomer(request.customerId());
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

    private Customer findCustomer(Long id) {
        return customers.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado"));
    }

    private static AccountResponse toResponse(Account account) {
        return new AccountResponse(account.getId(), account.getCustomer().getId(),
            account.getType(), account.getBalance());
    }
}
