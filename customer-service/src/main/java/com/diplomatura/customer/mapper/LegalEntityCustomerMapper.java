package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.entity.LegalEntityCustomer;
import com.diplomatura.customer.enums.CustomerType;
import org.springframework.stereotype.Component;

@Component
public class LegalEntityCustomerMapper implements CustomerSubtypeMapper<LegalEntityCustomer> {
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
