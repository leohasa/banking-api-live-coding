package gt.edu.cunoc.banking.customers.application.port.out;

import gt.edu.cunoc.banking.customers.application.readmodel.CustomerDetails;
import gt.edu.cunoc.banking.customers.application.readmodel.CustomerPage;
import gt.edu.cunoc.banking.customers.application.readmodel.CustomerSearch;
import java.util.Optional;

// Puerto de salida para lecturas: devuelve modelos de lectura, no el dominio.
public interface ICustomerQueryRepository {

    Optional<CustomerDetails> findDetailsById(Long id);

    CustomerPage findDetails(CustomerSearch search);
}
