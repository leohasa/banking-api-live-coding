package gt.edu.cunoc.banking.services;

import gt.edu.cunoc.banking.dto.CustomerDtos.CreateCustomerRequest;
import gt.edu.cunoc.banking.dto.CustomerDtos.CustomerResponse;
import gt.edu.cunoc.banking.models.Customer;
import gt.edu.cunoc.banking.repositories.CustomerRepository;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CustomerService {
    private final CustomerRepository customers;
    private final EmailService emailService;
    private final ImageStorageService imageStorageService;

    public CustomerService(CustomerRepository customers,
                           EmailService emailService,
                           ImageStorageService imageStorageService) {
        this.customers = customers;
        this.emailService = emailService;
        this.imageStorageService = imageStorageService;
    }

    public CustomerResponse create(CreateCustomerRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        Customer customer = new Customer(request.name().trim(), email);
        Customer saved = customers.save(customer);
        emailService.sendWelcome(saved.getEmail());
        return toResponse(saved);
    }

    public List<CustomerResponse> list() {
        return customers.findAll(Sort.by("id")).stream()
            .map(CustomerService::toResponse)
            .toList();
    }

    public CustomerResponse get(Long id) {
        return toResponse(findCustomer(id));
    }

    public CustomerResponse uploadPhoto(Long id, MultipartFile file) {
        Customer customer = findCustomer(id);
        String reference = imageStorageService.store(id, file);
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
