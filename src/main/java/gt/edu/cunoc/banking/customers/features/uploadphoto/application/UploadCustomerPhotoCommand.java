package gt.edu.cunoc.banking.customers.features.uploadphoto.application;

// Solo metadatos de la imagen: el caso de uso no conoce MultipartFile.
public record UploadCustomerPhotoCommand(Long customerId, String contentType, long size) {
}
