package gt.edu.cunoc.banking.customers.domain;

// Modelo de dominio: Java puro, sin anotaciones de persistencia.
public class Customer {
    private final Long id;
    private final String name;
    private final String email;
    private String photoReference;

    public Customer(String name, String email) {
        this(null, name, email, null);
    }

    public Customer(Long id, String name, String email, String photoReference) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.photoReference = photoReference;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhotoReference() { return photoReference; }

    public void setPhotoReference(String photoReference) {
        this.photoReference = photoReference;
    }
}
