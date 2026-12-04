package gt.edu.cunoc.banking.repositories;

import gt.edu.cunoc.banking.models.Account;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> findAllByCustomer_IdOrderByIdAsc(Long customerId);
}
