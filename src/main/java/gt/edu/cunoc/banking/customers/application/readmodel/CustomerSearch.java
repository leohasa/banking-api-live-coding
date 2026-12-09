package gt.edu.cunoc.banking.customers.application.readmodel;

// Criterios de búsqueda de clientes: filtro opcional, página y orden ya validados.
public record CustomerSearch(String name, int page, int size, String sortProperty, boolean ascending) {
}
