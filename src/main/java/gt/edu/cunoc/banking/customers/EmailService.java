package gt.edu.cunoc.banking.customers;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    public void sendWelcome(String email) {
        System.out.printf("[EMAIL SIMULADO] Bienvenida a %s%n", email);
    }
}
