package com.diplomatura.customer.mapper;

import com.diplomatura.customer.dto.CustomerResponse;
import com.diplomatura.customer.entity.Customer;
import com.diplomatura.customer.entity.IndividualCustomer;
import com.diplomatura.customer.entity.LegalEntityCustomer;
import com.diplomatura.customer.enums.CustomerType;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
    public CustomerResponse toResponse(Customer customer) {
        if (customer instanceof IndividualCustomer individual) {
            return new CustomerResponse(individual.getId(), CustomerType.INDIVIDUAL, individual.getEmail(),
                    individual.getName(), individual.getLastName(), individual.getDocument(), null, null);
        }
        LegalEntityCustomer legal = (LegalEntityCustomer) customer;
        return new CustomerResponse(legal.getId(), CustomerType.LEGAL_ENTITY, legal.getEmail(),
                null, null, null, legal.getBusinessName(), legal.getCuit());
    }
}
