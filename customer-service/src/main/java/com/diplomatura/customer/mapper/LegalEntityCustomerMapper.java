package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.dto.CreateLegalEntityCustomerRequest;
import com.diplomatura.customer.dto.UpdateLegalEntityCustomerRequest;
import com.diplomatura.customer.entity.LegalEntityCustomer;
import com.diplomatura.customer.enums.CustomerType;
import org.springframework.stereotype.Component;

@Component
public class LegalEntityCustomerMapper implements CustomerSubtypeMapper<LegalEntityCustomer> {
    public LegalEntityCustomer toEntity(CreateLegalEntityCustomerRequest request) {
        return new LegalEntityCustomer(request.businessName(), request.email(), request.cuit());
    }

    public void updateEntity(LegalEntityCustomer customer, UpdateLegalEntityCustomerRequest request) {
        customer.setBusinessName(request.businessName());
        customer.setEmail(request.email());
        customer.setCuit(request.cuit());
    }

    @Override
    public Class<LegalEntityCustomer> supportedType() {
        return LegalEntityCustomer.class;
    }

    @Override
    public CustomerResponse toResponse(LegalEntityCustomer customer) {
        return new CustomerResponse(customer.getId(), CustomerType.LEGAL_ENTITY, customer.getEmail(),
                null, null, null, customer.getBusinessName(), customer.getCuit());
    }
}
