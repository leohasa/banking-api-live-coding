package gt.edu.cunoc.banking.customers.features.list.application;

import gt.edu.cunoc.banking.customers.application.readmodel.CustomerDetails;
import gt.edu.cunoc.banking.customers.application.port.out.ICustomerQueryRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ListCustomersUseCase {
    private final ICustomerQueryRepository customers;

    public ListCustomersUseCase(ICustomerQueryRepository customers) {
        this.customers = customers;
    }

    @Transactional(readOnly = true)
    public List<CustomerDetails> handle(ListCustomersQuery query) {
        return customers.findAllDetails();
    }
}
