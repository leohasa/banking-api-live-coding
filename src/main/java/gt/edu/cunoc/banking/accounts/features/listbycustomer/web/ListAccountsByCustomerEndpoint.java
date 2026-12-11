package gt.edu.cunoc.banking.accounts.features.listbycustomer.web;

import gt.edu.cunoc.banking.accounts.application.readmodel.AccountDetails;
import gt.edu.cunoc.banking.accounts.domain.AccountType;
import gt.edu.cunoc.banking.accounts.features.listbycustomer.application.ListAccountsByCustomerQuery;
import gt.edu.cunoc.banking.accounts.features.listbycustomer.application.ListAccountsByCustomerUseCase;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.List;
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

    private record ListAccountsByCustomerResponse(
        Long id, Long customerId, AccountType type, BigDecimal balance
    ) {
    }

    private static final class ListAccountsByCustomerWebMapper {
        private ListAccountsByCustomerWebMapper() { }

        static ListAccountsByCustomerQuery toQuery(Long customerId) {
            return new ListAccountsByCustomerQuery(customerId);
        }

        static List<ListAccountsByCustomerResponse> toResponse(List<AccountDetails> accounts) {
            return accounts.stream()
                .map(a -> new ListAccountsByCustomerResponse(a.id(), a.customerId(), a.type(), a.balance()))
                .toList();
        }
    }
}
