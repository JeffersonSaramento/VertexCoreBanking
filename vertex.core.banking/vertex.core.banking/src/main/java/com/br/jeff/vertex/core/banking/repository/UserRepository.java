package com.br.jeff.vertex.core.banking.repository;

import com.br.jeff.vertex.core.banking.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    // Connexion do BD
}
