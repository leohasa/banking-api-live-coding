package gt.edu.cunoc.banking.customers.application.port.out;

import gt.edu.cunoc.banking.customers.domain.Customer;
import java.util.List;
import java.util.Optional;

// Puerto de salida: lo define el core y lo implementa el adaptador de persistencia.
public interface ICustomerRepository {

    Customer save(Customer customer);

    Optional<Customer> findById(Long id);

    boolean existsByEmail(String email);

    List<Customer> findAll();
}
