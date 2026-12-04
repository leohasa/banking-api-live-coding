package gt.edu.cunoc.banking.customers;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

// Suscriptor: envía la bienvenida solo si la transacción del registro se confirmó.
@Component
class WelcomeEmailListener {
    private final EmailSender emailSender;

    WelcomeEmailListener(EmailSender emailSender) {
        this.emailSender = emailSender;
    }

    @TransactionalEventListener // por defecto: AFTER_COMMIT
    void on(CustomerRegistered event) {
        emailSender.sendWelcome(event.email());
    }
}
