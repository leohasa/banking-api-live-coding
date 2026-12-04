package gt.edu.cunoc.banking.customers;

import java.util.Set;
import java.util.UUID;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

// Adaptador secundario: valida la imagen y simula el almacenamiento de objetos.
@Component
class MockPhotoStorage implements PhotoStorage {
    private static final long MAX_BYTES = 2L * 1024 * 1024;
    private static final Set<String> ALLOWED_TYPES =
        Set.of("image/png", "image/jpeg");

    @Override
    public String store(Long customerId, MultipartFile file) {
        if (file.isEmpty() || file.getSize() > MAX_BYTES) {
            throw new IllegalArgumentException("Imagen vacia o superior a 2 MB");
        }
        String type = file.getContentType();
        if (type == null || !ALLOWED_TYPES.contains(type)) {
            throw new IllegalArgumentException("Solo se aceptan PNG y JPEG");
        }

        String reference = "mock://customers/" + customerId + "/" + UUID.randomUUID();
        System.out.printf("[IMAGEN SIMULADA] cliente=%d tipo=%s bytes=%d referencia=%s%n",
            customerId, type, file.getSize(), reference);
        return reference;
    }
}
