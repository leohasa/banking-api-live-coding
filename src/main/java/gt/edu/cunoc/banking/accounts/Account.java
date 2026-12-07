package gt.edu.cunoc.banking.accounts;

import gt.edu.cunoc.banking.customers.infrastructure.persistence.CustomerJpaEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerJpaEntity customer;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 20)
    private AccountType type;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    protected Account() { }

    public Account(CustomerJpaEntity customer, AccountType type) {
        this.customer = customer;
        this.type = type;
        this.balance = BigDecimal.ZERO.setScale(2);
    }

    public Long getId() { return id; }
    public CustomerJpaEntity getCustomer() { return customer; }
    public AccountType getType() { return type; }
    public BigDecimal getBalance() { return balance; }
}
