package com.br.jeff.vertex.core.banking.repository;

import com.br.jeff.vertex.core.banking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    List<User> findByFullNameContainingIgnoreCase(String fullName);
    List<User> findByStatusTrue();
    List<User> findByStatusFalse();
    Optional<User> findByEmailIgnoreCase(String email);
    Optional<User> findByNumber(String number);
}