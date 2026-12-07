package gt.edu.cunoc.banking.customers.features.uploadphoto.web;

import gt.edu.cunoc.banking.customers.application.exception.CustomerNotFoundException;
import gt.edu.cunoc.banking.customers.application.exception.InvalidCustomerPhotoException;
import gt.edu.cunoc.banking.customers.features.uploadphoto.application.UploadCustomerPhotoUseCase;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class UploadCustomerPhotoEndpoint {
    private final UploadCustomerPhotoUseCase useCase;

    public UploadCustomerPhotoEndpoint(UploadCustomerPhotoUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping(value = "/api/customers/{id}/photo", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public UploadCustomerPhotoResponse upload(@PathVariable("id") Long id,
                                              @RequestParam("file") MultipartFile file) {
        return UploadCustomerPhotoWebMapper.toResponse(
            useCase.handle(UploadCustomerPhotoWebMapper.toCommand(id, file)));
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<Map<String, String>> notFound(CustomerNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(InvalidCustomerPhotoException.class)
    public ResponseEntity<Map<String, String>> invalidPhoto(InvalidCustomerPhotoException ex) {
        return ResponseEntity.badRequest()
            .body(Map.of("error", ex.getMessage()));
    }
}
