package gt.edu.cunoc.banking.customers.features.get.web;

import gt.edu.cunoc.banking.customers.application.exception.CustomerNotFoundException;
import gt.edu.cunoc.banking.customers.features.get.application.GetCustomerUseCase;
import jakarta.validation.constraints.Positive;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GetCustomerEndpoint {
    private final GetCustomerUseCase useCase;

    public GetCustomerEndpoint(GetCustomerUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/api/customers/{id}")
    public GetCustomerResponse get(@PathVariable("id") @Positive(message = "El identificador debe ser positivo") Long id) {
        return GetCustomerWebMapper.toResponse(useCase.handle(GetCustomerWebMapper.toQuery(id)));
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(CustomerNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(Map.of("error", ex.getMessage()));
    }
}
