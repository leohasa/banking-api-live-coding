package gt.edu.cunoc.banking.accounts.application.exception;

import gt.edu.cunoc.banking.shared.errors.NotFoundException;

public class AccountNotFoundException extends NotFoundException {

    public AccountNotFoundException() {
        super("Cuenta no encontrada");
    }
}
