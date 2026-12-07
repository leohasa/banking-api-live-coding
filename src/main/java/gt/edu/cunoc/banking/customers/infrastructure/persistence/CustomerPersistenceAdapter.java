package gt.edu.cunoc.banking.customers.infrastructure.persistence;

import gt.edu.cunoc.banking.customers.application.readmodel.CustomerDetails;
import gt.edu.cunoc.banking.customers.application.ICustomerLookup;
import gt.edu.cunoc.banking.customers.application.exception.DuplicateCustomerEmailException;
import gt.edu.cunoc.banking.customers.application.port.out.ICustomerQueryRepository;
import gt.edu.cunoc.banking.customers.application.port.out.ICustomerRepository;
import gt.edu.cunoc.banking.customers.domain.Customer;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

// Adaptador de salida: implementa el puerto con Spring Data JPA.
@Component
class CustomerPersistenceAdapter implements ICustomerRepository, ICustomerQueryRepository, ICustomerLookup {
    private final CustomerJpaRepository jpa;

    CustomerPersistenceAdapter(CustomerJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Customer save(Customer customer) {
        try {
            CustomerJpaEntity saved = jpa.save(CustomerPersistenceMapper.toEntity(customer));
            return CustomerPersistenceMapper.toDomain(saved);
        } catch (DataIntegrityViolationException ex) {
            if (violatesEmailUniqueness(ex)) {
                throw new DuplicateCustomerEmailException(customer.getEmail());
            }
            throw ex;
        }
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return jpa.findById(id).map(CustomerPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpa.existsByEmail(email);
    }

    @Override
    public List<Customer> findAll() {
        return jpa.findAll(Sort.by("id")).stream()
            .map(CustomerPersistenceMapper::toDomain)
            .toList();
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }

    @Override
    public Optional<CustomerDetails> findDetailsById(Long id) {
        return jpa.findById(id).map(CustomerPersistenceMapper::toDetails);
    }

    @Override
    public List<CustomerDetails> findAllDetails() {
        return jpa.findAll(Sort.by("id")).stream()
            .map(CustomerPersistenceMapper::toDetails)
            .toList();
    }

    // Solo la restricción única del correo se traduce a una excepción del core.
    private static boolean violatesEmailUniqueness(DataIntegrityViolationException ex) {
        for (Throwable cause = ex; cause != null; cause = cause.getCause()) {
            if (cause instanceof ConstraintViolationException violation
                    && violation.getConstraintName() != null
                    && violation.getConstraintName().toLowerCase(Locale.ROOT)
                        .contains(CustomerJpaEntity.EMAIL_UNIQUE_CONSTRAINT)) {
                return true;
            }
        }
        return false;
    }
}
