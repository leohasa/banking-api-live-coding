package gt.edu.cunoc.banking.accounts.features.transfer.web;

import gt.edu.cunoc.banking.accounts.features.transfer.application.TransferUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// 201 sin cabecera Location: no existe una ruta de detalle de transferencia.
@RestController
public class TransferEndpoint {

    private final TransferUseCase useCase;

    public TransferEndpoint(TransferUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/api/transfers")
    public ResponseEntity<TransferResponse> transfer(@Valid @RequestBody TransferRequest request) {
        TransferResponse body = TransferWebMapper.toResponse(
            useCase.handle(TransferWebMapper.toCommand(request)));
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }
}
