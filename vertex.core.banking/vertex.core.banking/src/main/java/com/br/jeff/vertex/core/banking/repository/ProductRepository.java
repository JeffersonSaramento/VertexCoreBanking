package com.br.jeff.vertex.core.banking.repository;

import com.br.jeff.vertex.core.banking.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    List<Product> findByCategory(String category);
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByActiveTrue();
    List<Product> findByActiveFalse();
    Optional<Product> findByCodeIgnoreCase(String code);

    UUID id(UUID id);
}
