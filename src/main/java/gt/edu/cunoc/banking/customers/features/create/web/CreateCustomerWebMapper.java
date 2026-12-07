package gt.edu.cunoc.banking.customers.features.create.web;

import gt.edu.cunoc.banking.customers.features.create.application.CreateCustomerCommand;
import gt.edu.cunoc.banking.customers.features.create.application.CreateCustomerResult;

// Traduce entre el contrato HTTP y el contrato del caso de uso.
final class CreateCustomerWebMapper {
    private CreateCustomerWebMapper() { }

    static CreateCustomerCommand toCommand(CreateCustomerRequest request) {
        return new CreateCustomerCommand(request.name(), request.email());
    }

    static CreateCustomerResponse toResponse(CreateCustomerResult result) {
        return new CreateCustomerResponse(result.id(), result.name(),
            result.email(), result.photoReference());
    }
}
