package gt.edu.cunoc.banking.customers;

import gt.edu.cunoc.banking.customers.CustomerDtos.CreateCustomerRequest;
import gt.edu.cunoc.banking.customers.CustomerDtos.CustomerResponse;
import gt.edu.cunoc.banking.customers.application.port.out.ICustomerRepository;
import gt.edu.cunoc.banking.customers.domain.Customer;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CustomerService {
    private final ICustomerRepository customers;
    private final ApplicationEventPublisher events;
    private final PhotoStorage photoStorage;

    public CustomerService(ICustomerRepository customers,
                           ApplicationEventPublisher events,
                           PhotoStorage photoStorage) {
        this.customers = customers;
        this.events = events;
        this.photoStorage = photoStorage;
    }

    // El publicador no conoce a los suscriptores: solo anuncia que el cliente se registró.
    @Transactional
    public CustomerResponse create(CreateCustomerRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        Customer saved = customers.save(new Customer(request.name().trim(), email));
        events.publishEvent(new CustomerRegistered(saved.getId(), saved.getEmail()));
        return toResponse(saved);
    }

    public List<CustomerResponse> list() {
        return customers.findAll().stream()
            .map(CustomerService::toResponse)
            .toList();
    }

    public CustomerResponse get(Long id) {
        return toResponse(findCustomer(id));
    }

    public CustomerResponse uploadPhoto(Long id, MultipartFile file) {
        Customer customer = findCustomer(id);
        String reference = photoStorage.store(id, file);
        customer.setPhotoReference(reference);
        return toResponse(customers.save(customer));
    }

    private Customer findCustomer(Long id) {
        return customers.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado"));
    }

    private static CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(),
            customer.getEmail(), customer.getPhotoReference());
    }
}
