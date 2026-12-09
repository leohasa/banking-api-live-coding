package gt.edu.cunoc.banking.customers.features.list.web;

import gt.edu.cunoc.banking.customers.features.list.application.ListCustomersUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ListCustomersEndpoint {
    private final ListCustomersUseCase useCase;

    public ListCustomersEndpoint(ListCustomersUseCase useCase) {
        this.useCase = useCase;
    }

    // Sin anotación, Spring llena el Request desde los parámetros de consulta (?name=&page=&size=&sort=).
    @GetMapping("/api/customers")
    public ListCustomersPageResponse list(@Valid ListCustomersRequest request) {
        return ListCustomersWebMapper.toResponse(
            useCase.handle(ListCustomersWebMapper.toQuery(request)));
    }
}
