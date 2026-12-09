package gt.edu.cunoc.banking.customers.features.list.web;

import java.util.List;

public record ListCustomersPageResponse(List<ListCustomersResponse> content, PageMetadata page) {

    public record PageMetadata(int size, int number, long totalElements, int totalPages) {
    }
}
