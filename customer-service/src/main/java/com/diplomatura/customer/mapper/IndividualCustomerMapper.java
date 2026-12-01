package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.dto.CreateIndividualCustomerRequest;
import com.diplomatura.customer.dto.UpdateIndividualCustomerRequest;
import com.diplomatura.customer.entity.IndividualCustomer;
import com.diplomatura.customer.enums.CustomerType;
import org.springframework.stereotype.Component;

@Component
public class IndividualCustomerMapper implements CustomerSubtypeMapper<IndividualCustomer> {
    public IndividualCustomer toEntity(CreateIndividualCustomerRequest request) {
        return new IndividualCustomer(request.name(), request.lastName(), request.email(), request.document());
    }

    public void updateEntity(IndividualCustomer customer, UpdateIndividualCustomerRequest request) {
        customer.setName(request.name());
        customer.setLastName(request.lastName());
        customer.setEmail(request.email());
        customer.setDocument(request.document());
    }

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
