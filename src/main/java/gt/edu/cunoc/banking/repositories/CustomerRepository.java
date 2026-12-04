package gt.edu.cunoc.banking.repositories;

import gt.edu.cunoc.banking.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
