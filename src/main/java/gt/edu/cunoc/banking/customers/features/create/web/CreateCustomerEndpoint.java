package gt.edu.cunoc.banking.customers.features.create.web;

import gt.edu.cunoc.banking.customers.features.create.application.CreateCustomerUseCase;
import gt.edu.cunoc.banking.customers.features.create.application.CreateCustomerResult;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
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
}
