package com.diplomatura.customer.entity;

import com.diplomatura.customer.enums.CustomerType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("LEGAL_ENTITY")
public class LegalEntityCustomer extends Customer {
    @Column(name = "business_name", length = 120)
    private String businessName;
    @Column(unique = true, length = 11)
    private String cuit;

    protected LegalEntityCustomer() {
    }

    public LegalEntityCustomer(String businessName, String email, String cuit) {
        super(email);
        this.businessName = businessName;
        this.cuit = cuit;
    }

    public String getBusinessName() { return businessName; }
    public void setBusinessName(String businessName) { this.businessName = businessName; }
    public String getCuit() { return cuit; }
    public void setCuit(String cuit) { this.cuit = cuit; }
    @Override public CustomerType getCustomerType() { return CustomerType.LEGAL_ENTITY; }
}
