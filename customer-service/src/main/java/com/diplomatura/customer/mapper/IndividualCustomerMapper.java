package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.entity.IndividualCustomer;
import com.diplomatura.customer.enums.CustomerType;
import org.springframework.stereotype.Component;

@Component
public class IndividualCustomerMapper implements CustomerSubtypeMapper<IndividualCustomer> {
    @Override
    public Class<IndividualCustomer> supportedType() {
        return IndividualCustomer.class;
    }

    @Override
    public CustomerResponse toResponse(IndividualCustomer customer) {
        return new CustomerResponse(customer.getId(), CustomerType.INDIVIDUAL, customer.getEmail(),
                customer.getName(), customer.getLastName(), customer.getDocument(), null, null);
    }
}
