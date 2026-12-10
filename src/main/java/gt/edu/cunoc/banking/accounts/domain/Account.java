package gt.edu.cunoc.banking.accounts.domain;

import java.math.BigDecimal;

// Modelo de dominio: Java puro; conoce al cliente solo por su id.
public class Account {
    private final Long id;
    private final Long customerId;
    private final AccountType type;
    private final BigDecimal balance;

    public Account(Long customerId, AccountType type) {
        this(null, customerId, type, BigDecimal.ZERO.setScale(2));
    }

    public Account(Long id, Long customerId, AccountType type, BigDecimal balance) {
        this.id = id;
        this.customerId = customerId;
        this.type = type;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public Long getCustomerId() { return customerId; }
    public AccountType getType() { return type; }
    public BigDecimal getBalance() { return balance; }

    // Account es inmutable: un saldo nuevo es una copia con el mismo id.
    public Account withBalance(BigDecimal newBalance) {
        return new Account(id, customerId, type, newBalance);
    }
}
