package com.br.jeff.vertex.core.banking.repository;

import com.br.jeff.vertex.core.banking.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, Long> {
    boolean existsByAccountNumber(String accountNumber);
    List<Account> findByUser_Id(UUID userId);
}