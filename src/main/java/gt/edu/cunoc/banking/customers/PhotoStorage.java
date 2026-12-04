package gt.edu.cunoc.banking.customers;

import org.springframework.web.multipart.MultipartFile;

// Puerto: guarda la fotografía de un cliente y devuelve una referencia para consultarla.
public interface PhotoStorage {

    String store(Long customerId, MultipartFile file);
}
