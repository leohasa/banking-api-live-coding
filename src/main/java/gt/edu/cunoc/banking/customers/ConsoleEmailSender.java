package gt.edu.cunoc.banking.customers;

import org.springframework.stereotype.Component;

// Adaptador secundario: simula el proveedor de correo imprimiendo en consola.
@Component
class ConsoleEmailSender implements EmailSender {

    @Override
    public void sendWelcome(String email) {
        System.out.printf("[EMAIL SIMULADO] Bienvenida a %s%n", email);
    }
}
