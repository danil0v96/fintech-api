package com.diplomatura.product.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("ACCOUNT")
public class Account extends Product {
    @Column(nullable = false, unique = true, length = 22)
    private String cbu;
    @Column(nullable = false, unique = true, length = 50)
    private String alias;
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    protected Account() {
    }

    public Account(String cbu, String alias, Long customerId) {
        super(customerId);
        this.cbu = cbu;
        this.alias = alias;
        this.balance = BigDecimal.ZERO;
    }

    public String getCbu() { return cbu; }
    public void setCbu(String cbu) { this.cbu = cbu; }
    public String getAlias() { return alias; }
    public void setAlias(String alias) { this.alias = alias; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}
