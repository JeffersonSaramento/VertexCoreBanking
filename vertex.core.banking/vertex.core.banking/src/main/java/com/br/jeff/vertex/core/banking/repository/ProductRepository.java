package com.br.jeff.vertex.core.banking.repository;

import com.br.jeff.vertex.core.banking.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    // Connexion do BD
}
