package gt.edu.cunoc.banking.customers;

import gt.edu.cunoc.banking.customers.CustomerDtos.CustomerResponse;
import gt.edu.cunoc.banking.customers.application.port.out.ICustomerRepository;
import gt.edu.cunoc.banking.customers.domain.Customer;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CustomerService {
    private final ICustomerRepository customers;
    private final PhotoStorage photoStorage;

    public CustomerService(ICustomerRepository customers, PhotoStorage photoStorage) {
        this.customers = customers;
        this.photoStorage = photoStorage;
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
