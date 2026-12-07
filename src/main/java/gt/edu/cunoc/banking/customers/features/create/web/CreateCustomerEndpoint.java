package gt.edu.cunoc.banking.customers.features.create.web;

import gt.edu.cunoc.banking.customers.application.exception.DuplicateCustomerEmailException;
import gt.edu.cunoc.banking.customers.features.create.application.CreateCustomerUseCase;
import gt.edu.cunoc.banking.customers.features.create.application.CreateCustomerResult;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// REPR: un Endpoint por operación; solo traduce HTTP y delega en el caso de uso.
@RestController
public class CreateCustomerEndpoint {
    private final CreateCustomerUseCase useCase;

    public CreateCustomerEndpoint(CreateCustomerUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/api/customers")
    public ResponseEntity<CreateCustomerResponse> create(
            @Valid @RequestBody CreateCustomerRequest request) {
        CreateCustomerResult result = useCase.handle(CreateCustomerWebMapper.toCommand(request));
        return ResponseEntity.created(URI.create("/api/customers/" + result.id()))
            .body(CreateCustomerWebMapper.toResponse(result));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> invalidRequest() {
        return ResponseEntity.badRequest()
            .body(Map.of("error", "Nombre o correo invalido"));
    }

    @ExceptionHandler(DuplicateCustomerEmailException.class)
    public ResponseEntity<Map<String, String>> duplicateEmail() {
        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(Map.of("error", "Conflicto de datos del cliente"));
    }
}
