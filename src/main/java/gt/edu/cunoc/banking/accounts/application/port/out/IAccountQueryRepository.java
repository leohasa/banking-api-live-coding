package gt.edu.cunoc.banking.accounts.application.port.out;

import gt.edu.cunoc.banking.accounts.application.readmodel.AccountDetails;
import java.util.List;

public interface IAccountQueryRepository {

    List<AccountDetails> findAllByCustomerId(Long customerId);

    boolean existsById(Long id);
}
