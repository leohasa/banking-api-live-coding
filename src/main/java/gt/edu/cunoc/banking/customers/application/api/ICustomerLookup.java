package gt.edu.cunoc.banking.customers.application.api;

// Única puerta de entrada de otros módulos (accounts) hacia customers.
public interface ICustomerLookup {

    boolean existsById(Long id);
}
