package com.diplomatura.customer.entity;

import com.diplomatura.customer.enums.CustomerType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("INDIVIDUAL")
public class IndividualCustomer extends Customer {
    @Column(length = 80)
    private String name;
    @Column(name = "last_name", length = 80)
    private String lastName;
    @Column(unique = true, length = 20)
    private String document;

    protected IndividualCustomer() {
    }

    public IndividualCustomer(String name, String lastName, String email, String document) {
        super(email);
        this.name = name;
        this.lastName = lastName;
        this.document = document;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getDocument() { return document; }
    public void setDocument(String document) { this.document = document; }
    @Override public CustomerType getCustomerType() { return CustomerType.INDIVIDUAL; }
}
