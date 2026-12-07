package gt.edu.cunoc.banking.accounts.features.open.web;

import gt.edu.cunoc.banking.accounts.features.open.application.OpenAccountUseCase;
import gt.edu.cunoc.banking.customers.application.exception.CustomerNotFoundException;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// 201 sin cabecera Location: no existe una ruta de detalle de cuenta.
@RestController
public class OpenAccountEndpoint {
    private final OpenAccountUseCase useCase;

    public OpenAccountEndpoint(OpenAccountUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping("/api/accounts")
    public ResponseEntity<OpenAccountResponse> open(@Valid @RequestBody OpenAccountRequest request) {
        OpenAccountResponse body = OpenAccountWebMapper.toResponse(
            useCase.handle(OpenAccountWebMapper.toCommand(request)));
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(CustomerNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> invalidRequest() {
        return ResponseEntity.badRequest()
            .body(Map.of("error", "Cliente o tipo de cuenta invalido"));
    }
}
