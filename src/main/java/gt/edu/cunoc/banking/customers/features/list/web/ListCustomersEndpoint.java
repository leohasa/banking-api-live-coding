package gt.edu.cunoc.banking.customers.features.list.web;

import gt.edu.cunoc.banking.customers.features.list.application.ListCustomersUseCase;
import gt.edu.cunoc.banking.customers.features.list.application.ListCustomersQuery;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ListCustomersEndpoint {
    private final ListCustomersUseCase useCase;

    public ListCustomersEndpoint(ListCustomersUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/api/customers")
    public List<ListCustomersResponse> list() {
        return ListCustomersWebMapper.toResponse(useCase.handle(new ListCustomersQuery()));
    }
}
