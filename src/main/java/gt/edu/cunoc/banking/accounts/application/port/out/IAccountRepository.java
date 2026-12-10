package gt.edu.cunoc.banking.accounts.application.port.out;

import gt.edu.cunoc.banking.accounts.domain.Account;
import java.util.Optional;

public interface IAccountRepository {

    Account save(Account account);

    Optional<Account> findById(Long id);
}
