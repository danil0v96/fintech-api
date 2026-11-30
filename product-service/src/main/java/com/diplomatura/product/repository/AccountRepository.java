package com.diplomatura.product.repository;

import com.diplomatura.product.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByCbu(String cbu);
}
