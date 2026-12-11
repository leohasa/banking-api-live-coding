package gt.edu.cunoc.banking.customers.features.edit.application;

import gt.edu.cunoc.banking.customers.application.exception.CustomerNotFoundException;
import gt.edu.cunoc.banking.customers.application.exception.DuplicateCustomerEmailException;
import gt.edu.cunoc.banking.customers.application.port.out.ICustomerRepository;
import gt.edu.cunoc.banking.customers.application.utils.CustomerUtils;
import gt.edu.cunoc.banking.customers.domain.Customer;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Caso de uso "editar cliente": cambia nombre y correo con la misma normalización que el registro.
@Service
public class EditCustomerUseCase {

    private final ICustomerRepository customers;

    public EditCustomerUseCase(ICustomerRepository customers) {
        this.customers = customers;
    }

    @Transactional
    public EditCustomerResult handle(EditCustomerCommand command) {
        String name = CustomerUtils.normalizeName(command.name());
        String email = CustomerUtils.normalizeEmail(command.email());

        Customer customer = customers.findById(command.id())
            .orElseThrow(() -> new CustomerNotFoundException("Cliente no encontrado"));

        // Conservar el propio correo no es un duplicado: solo se valida si cambia.
        if (!email.equals(customer.getEmail()) && customers.existsByEmail(email)) {
            throw new DuplicateCustomerEmailException(email);
        }

        customer.setName(name);
        customer.setEmail(email);

        Customer saved = customers.save(customer);
        return new EditCustomerResult(saved.getId(), saved.getName(), saved.getEmail());
    }
}
