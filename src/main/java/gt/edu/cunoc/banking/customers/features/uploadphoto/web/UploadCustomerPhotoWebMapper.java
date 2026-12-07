package gt.edu.cunoc.banking.customers.features.uploadphoto.web;

import gt.edu.cunoc.banking.customers.features.uploadphoto.application.UploadCustomerPhotoCommand;
import gt.edu.cunoc.banking.customers.features.uploadphoto.application.UploadCustomerPhotoResult;
import org.springframework.web.multipart.MultipartFile;

// El MultipartFile termina aquí: al Command solo pasan el tipo y el tamaño.
final class UploadCustomerPhotoWebMapper {
    private UploadCustomerPhotoWebMapper() { }

    static UploadCustomerPhotoCommand toCommand(Long customerId, MultipartFile file) {
        return new UploadCustomerPhotoCommand(customerId, file.getContentType(), file.getSize());
    }

    static UploadCustomerPhotoResponse toResponse(UploadCustomerPhotoResult result) {
        return new UploadCustomerPhotoResponse(result.id(), result.name(),
            result.email(), result.photoReference());
    }
}
