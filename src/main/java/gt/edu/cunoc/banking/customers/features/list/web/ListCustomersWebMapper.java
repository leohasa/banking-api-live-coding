package gt.edu.cunoc.banking.customers.features.list.web;

import gt.edu.cunoc.banking.customers.application.readmodel.CustomerPage;
import gt.edu.cunoc.banking.customers.features.list.application.ListCustomersQuery;

final class ListCustomersWebMapper {
    static final int DEFAULT_SIZE = 20;
    static final String DEFAULT_SORT = "name,asc";

    private ListCustomersWebMapper() { }

    static ListCustomersQuery toQuery(ListCustomersRequest request) {
        String[] sort = (request.sort() == null ? DEFAULT_SORT : request.sort()).split(",");
        String name = request.name() == null || request.name().isBlank() ? null : request.name().strip();
        return new ListCustomersQuery(
            name,
            request.page() == null ? 0 : request.page(),
            request.size() == null ? DEFAULT_SIZE : request.size(),
            sort[0],
            "asc".equals(sort[1]));
    }

    static ListCustomersPageResponse toResponse(CustomerPage page) {
        return new ListCustomersPageResponse(
            page.content().stream()
                .map(c -> new ListCustomersResponse(c.id(), c.name(), c.email(), c.photoReference()))
                .toList(),
            new ListCustomersPageResponse.PageMetadata(
                page.size(), page.page(), page.totalElements(), page.totalPages()));
    }
}
