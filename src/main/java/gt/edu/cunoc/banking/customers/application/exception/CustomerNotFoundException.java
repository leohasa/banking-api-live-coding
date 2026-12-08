package gt.edu.cunoc.banking.customers.application.exception;

import gt.edu.cunoc.banking.shared.errors.NotFoundException;

public class CustomerNotFoundException extends NotFoundException {

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
