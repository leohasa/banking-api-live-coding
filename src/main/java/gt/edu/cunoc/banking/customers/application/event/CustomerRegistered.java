package gt.edu.cunoc.banking.customers.application.event;

// Evento: un hecho del pasado que otros componentes pueden atender.
public record CustomerRegistered(Long customerId, String email) {
}
