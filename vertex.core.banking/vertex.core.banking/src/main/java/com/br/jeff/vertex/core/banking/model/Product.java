package com.br.jeff.vertex.core.banking.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Auto increment
    private UUID id;

    @Column(name = "code", nullable = false, length = 50, unique = true)
    private String code;

    @Column(name = "name", nullable = false, length = 120)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "category", nullable = false, length = 40)
    private String category;

    @Column(name = "price", nullable = false)
    private BigDecimal price = BigDecimal.ZERO;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency = "BRL";

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @Column(name = "version", nullable = false)
    private Long version = 0L;

    @Column(name = "created_at", nullable = false)
    private Timestamp created_at;

    @Column(name = "updated_at", nullable = false)
    private Timestamp updated_at;

    @PrePersist // this function is called on first create, for set a time in created_at and updated_at
    protected void onCreate() {
        Timestamp now = new Timestamp(System.currentTimeMillis()); // take time for to replace created_at and updated_at if necessary
        if (this.created_at == null) {
            this.created_at = now;
        }
        if (this.updated_at == null) {
            this.updated_at = now;
        }
    }
    @PreUpdate // This function is called if any change in variables, in patch ou put (Method http)
    protected void onUpdate() {
        this.updated_at = new Timestamp(System.currentTimeMillis()); // take time for to replace created_at and updated_at if necessary
    }
}
/*
CREATE TABLE products (
    id UUID PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    description TEXT,
    category VARCHAR(40) NOT NULL,
    price NUMERIC(19, 2) NOT NULL DEFAULT 0.00,
    currency CHAR(3) NOT NULL DEFAULT 'BRL',
    active BOOLEAN NOT NULL DEFAULT TRUE,
    version BIGINT NOT NULL DEFAULT 0,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);
 */
