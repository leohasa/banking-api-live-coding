package gt.edu.cunoc.banking.accounts.features.open.web;

import gt.edu.cunoc.banking.accounts.features.open.application.OpenAccountCommand;
import gt.edu.cunoc.banking.accounts.features.open.application.OpenAccountResult;

final class OpenAccountWebMapper {
    private OpenAccountWebMapper() { }

    static OpenAccountCommand toCommand(OpenAccountRequest request) {
        return new OpenAccountCommand(request.customerId(), request.type());
    }

    static OpenAccountResponse toResponse(OpenAccountResult result) {
        return new OpenAccountResponse(result.id(), result.customerId(),
            result.type(), result.balance());
    }
}
