package gt.edu.cunoc.banking.customers;

// Puerto: contrato definido por quien lo necesita, no por el proveedor de correo.
public interface EmailSender {

    void sendWelcome(String email);
}
