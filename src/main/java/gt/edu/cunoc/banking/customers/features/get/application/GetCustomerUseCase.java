package gt.edu.cunoc.banking.customers.features.get.application;

import gt.edu.cunoc.banking.customers.application.readmodel.CustomerDetails;
import gt.edu.cunoc.banking.customers.application.exception.CustomerNotFoundException;
import gt.edu.cunoc.banking.customers.application.port.out.ICustomerQueryRepository;

// Variante estricta: sin anotaciones de Spring; se registra con @Bean en BankingConfiguration.
public class GetCustomerUseCase {
    private final ICustomerQueryRepository customers;

    public GetCustomerUseCase(ICustomerQueryRepository customers) {
        this.customers = customers;
    }

    public CustomerDetails handle(GetCustomerQuery query) {
        return customers.findDetailsById(query.id())
            .orElseThrow(() -> new CustomerNotFoundException("Cliente no encontrado"));
    }
}
