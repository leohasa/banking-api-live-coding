package gt.edu.cunoc.banking.customers.application.exception;

public class DuplicateCustomerEmailException extends RuntimeException {

    public DuplicateCustomerEmailException(String email) {
        super("El correo ya esta registrado: " + email);
    }
}
