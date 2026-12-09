package gt.edu.cunoc.banking.customers.features.list.application;

public record ListCustomersQuery(String name, int page, int size, String sortProperty, boolean ascending) {
}
