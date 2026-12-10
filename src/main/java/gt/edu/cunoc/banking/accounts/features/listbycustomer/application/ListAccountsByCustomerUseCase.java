package gt.edu.cunoc.banking.accounts.features.listbycustomer.application;

import gt.edu.cunoc.banking.accounts.application.readmodel.AccountDetails;
import gt.edu.cunoc.banking.accounts.application.port.out.IAccountQueryRepository;
import gt.edu.cunoc.banking.customers.application.api.ICustomerLookup;
import gt.edu.cunoc.banking.customers.application.exception.CustomerNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListAccountsByCustomerUseCase {
    private final IAccountQueryRepository accounts;
    private final ICustomerLookup customers;

    public ListAccountsByCustomerUseCase(IAccountQueryRepository accounts, ICustomerLookup customers) {
        this.accounts = accounts;
        this.customers = customers;
    }

    @Transactional(readOnly = true)
    public List<AccountDetails> handle(ListAccountsByCustomerQuery query) {
        if (!customers.existsById(query.customerId())) {
            throw new CustomerNotFoundException("Cliente no encontrado");
        }
        return accounts.findAllByCustomerId(query.customerId());
    }
}
