package gt.edu.cunoc.banking.customers.features.get.web;

import gt.edu.cunoc.banking.customers.application.readmodel.CustomerDetails;
import gt.edu.cunoc.banking.customers.features.get.application.GetCustomerQuery;

final class GetCustomerWebMapper {
    private GetCustomerWebMapper() { }

    static GetCustomerQuery toQuery(Long id) {
        return new GetCustomerQuery(id);
    }

    static GetCustomerResponse toResponse(CustomerDetails details) {
        return new GetCustomerResponse(details.id(), details.name(),
            details.email(), details.photoReference());
    }
}
