package com.br.jeff.vertex.core.banking.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "users") // Nome tabela
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Auto increment
    private UUID id;

    @Column(name = "full_name", nullable = false, length = 150)
    private String full_name;

    @Column(name = "email", nullable = false, length = 180, unique = true)
    private String email;

    @Column(name = "document_number", nullable = false, length = 14, unique = true)
    private String number;

    @Column(name = "password_hash", nullable = false, length = 255)
    private String password_hash;

    @Column(name = "role", nullable = false, length = 30)
    private String role = "CUSTOMER";

    @Column(name = "status", nullable = false, length = 20)
    private String status = "ACTIVE";

    @Column(name = "created_at", nullable = false)
    private Timestamp created_at;

    @Column(name = "updated_at", nullable = false)
    private Timestamp updated_at;

    @PrePersist // É chamado a primeira vez que e criado o objeto para deixar os valores de created e updated nao nulos
    protected void onCreate() {
        Timestamp now = new Timestamp(System.currentTimeMillis()); // Pega o time stamp de agora para substituir se preciso
        if (this.created_at == null) {
            this.created_at = now;
        }
        if (this.updated_at == null) {
            this.updated_at = now;
        }
        if (this.role == null) {
            this.role = "CUSTOMER";
        }
        if (this.status == null) {
            this.status = "ACTIVE";
        }
    }
    @PreUpdate // É chamado assim quando algum valor e alterado, na pratica com put ou patch no metodo Http
    protected void onUpdate() {
        this.updated_at = new Timestamp(System.currentTimeMillis()); // Pega o time stamp de agora para substituir se preciso
    }
}
/*
CREATE TABLE users (
    id UUID PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(180) NOT NULL UNIQUE,
    document_number VARCHAR(14) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(30) NOT NULL DEFAULT 'CUSTOMER',
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
);
 */