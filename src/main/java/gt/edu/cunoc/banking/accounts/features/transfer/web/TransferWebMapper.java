package gt.edu.cunoc.banking.accounts.features.transfer.web;

import gt.edu.cunoc.banking.accounts.features.transfer.application.TransferCommand;
import gt.edu.cunoc.banking.accounts.features.transfer.application.TransferResult;

final class TransferWebMapper {

    private TransferWebMapper() { }

    static TransferCommand toCommand(TransferRequest request) {
        return new TransferCommand(request.sourceAccountId(), request.targetAccountId(), request.amount());
    }

    static TransferResponse toResponse(TransferResult result) {
        return new TransferResponse(result.transferId(), result.sourceAccountId(), result.sourceBalance(),
            result.targetAccountId(), result.targetBalance(), result.amount(), result.occurredAt());
    }
}
