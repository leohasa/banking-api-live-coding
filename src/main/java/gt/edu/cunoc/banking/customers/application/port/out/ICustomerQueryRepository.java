package gt.edu.cunoc.banking.customers.application.port.out;

import gt.edu.cunoc.banking.customers.application.readmodel.CustomerDetails;
import java.util.List;
import java.util.Optional;

// Puerto de salida para lecturas: devuelve modelos de lectura, no el dominio.
public interface ICustomerQueryRepository {

    Optional<CustomerDetails> findDetailsById(Long id);

    List<CustomerDetails> findAllDetails();
}
