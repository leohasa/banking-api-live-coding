package gt.edu.cunoc.banking.customers.features.list.web;

import gt.edu.cunoc.banking.customers.application.readmodel.CustomerDetails;
import java.util.List;

final class ListCustomersWebMapper {
    private ListCustomersWebMapper() { }

    static List<ListCustomersResponse> toResponse(List<CustomerDetails> customers) {
        return customers.stream()
            .map(c -> new ListCustomersResponse(c.id(), c.name(), c.email(), c.photoReference()))
            .toList();
    }
}
