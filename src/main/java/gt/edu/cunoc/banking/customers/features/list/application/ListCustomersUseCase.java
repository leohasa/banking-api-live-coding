package gt.edu.cunoc.banking.customers.features.list.application;

import gt.edu.cunoc.banking.customers.application.port.out.ICustomerQueryRepository;
import gt.edu.cunoc.banking.customers.application.readmodel.CustomerPage;
import gt.edu.cunoc.banking.customers.application.readmodel.CustomerSearch;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListCustomersUseCase {
    private final ICustomerQueryRepository customers;

    public ListCustomersUseCase(ICustomerQueryRepository customers) {
        this.customers = customers;
    }

    @Transactional(readOnly = true)
    public CustomerPage handle(ListCustomersQuery query) {
        return customers.findDetails(new CustomerSearch(
            query.name(), query.page(), query.size(), query.sortProperty(), query.ascending()));
    }
}
