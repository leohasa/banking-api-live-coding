package gt.edu.cunoc.banking.accounts.application.port.out;

import gt.edu.cunoc.banking.accounts.domain.Account;

public interface IAccountRepository {

    Account save(Account account);
}
