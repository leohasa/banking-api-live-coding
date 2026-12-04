package gt.edu.cunoc.banking.customers;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class CustomerDtos {
    private CustomerDtos() { }

    public record CreateCustomerRequest(
        @NotBlank @Size(max = 120) String name,
        @NotBlank @Email @Size(max = 254) String email
    ) { }

    public record CustomerResponse(
        Long id, String name, String email, String photoReference
    ) { }
}
