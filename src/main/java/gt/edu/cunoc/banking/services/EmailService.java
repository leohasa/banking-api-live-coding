package gt.edu.cunoc.banking.services;

import org.springframework.stereotype.Service;

@Service
public class EmailService {
    public void sendWelcome(String email) {
        System.out.printf("[EMAIL SIMULADO] Bienvenida a %s%n", email);
    }
}
