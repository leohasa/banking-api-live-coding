package gt.edu.cunoc.banking.accounts.features.open.application;

import gt.edu.cunoc.banking.accounts.application.port.out.IAccountRepository;
import gt.edu.cunoc.banking.accounts.domain.Account;
import gt.edu.cunoc.banking.customers.application.api.ICustomerLookup;
import gt.edu.cunoc.banking.customers.application.exception.CustomerNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Caso de uso "abrir cuenta": consulta a customers solo mediante ICustomerLookup.
@Service
public class OpenAccountUseCase {
    private final IAccountRepository accounts;
    private final ICustomerLookup customers;

    public OpenAccountUseCase(IAccountRepository accounts, ICustomerLookup customers) {
        this.accounts = accounts;
        this.customers = customers;
    }

    @Transactional
    public OpenAccountResult handle(OpenAccountCommand command) {
        if (!customers.existsById(command.customerId())) {
            throw new CustomerNotFoundException("Cliente no encontrado");
        }

        Account saved = accounts.save(new Account(command.customerId(), command.type()));
        return new OpenAccountResult(saved.getId(), saved.getCustomerId(),
            saved.getType(), saved.getBalance());
    }
}
