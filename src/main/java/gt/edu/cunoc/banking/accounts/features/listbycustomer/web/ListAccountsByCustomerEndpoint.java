package gt.edu.cunoc.banking.accounts.features.listbycustomer.web;

import gt.edu.cunoc.banking.accounts.features.listbycustomer.application.ListAccountsByCustomerUseCase;
import java.util.List;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ListAccountsByCustomerEndpoint {
    private final ListAccountsByCustomerUseCase useCase;

    public ListAccountsByCustomerEndpoint(ListAccountsByCustomerUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/api/customers/{id}/accounts")
    public List<ListAccountsByCustomerResponse> list(@PathVariable("id") @Positive(message = "El identificador debe ser positivo") Long id) {
        return ListAccountsByCustomerWebMapper.toResponse(
            useCase.handle(ListAccountsByCustomerWebMapper.toQuery(id)));
    }
}
