package gt.edu.cunoc.banking.customers.application.utils;

import java.util.Locale;

// Normalización compartida por los casos de uso que reciben nombre y correo (registrar y editar).
public final class CustomerUtils {

    private CustomerUtils() { }

    public static String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    public static String normalizeName(String name) {
        return name.trim();
    }
}
