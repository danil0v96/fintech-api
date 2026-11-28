package com.diplomatura.customer.repository;

import com.diplomatura.customer.entity.Customer;
import com.diplomatura.customer.enums.CustomerType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByCustomerType(CustomerType customerType);
}
