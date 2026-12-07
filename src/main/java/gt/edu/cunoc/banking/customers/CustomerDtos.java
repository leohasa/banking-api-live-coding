package gt.edu.cunoc.banking.customers;

public final class CustomerDtos {
    private CustomerDtos() { }

    public record CustomerResponse(
        Long id, String name, String email, String photoReference
    ) { }
}
