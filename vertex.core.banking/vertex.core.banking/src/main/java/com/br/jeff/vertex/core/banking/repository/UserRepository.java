package com.br.jeff.vertex.core.banking.repository;

import com.br.jeff.vertex.core.banking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    List<User> findByFullNameContainingIgnoreCase(String fullName);
    List<User> findByStatusTrue();
    List<User> findByStatusFalse();

    boolean existsByEmail(String email);

    boolean existsByNumber(String documentNumber);
}