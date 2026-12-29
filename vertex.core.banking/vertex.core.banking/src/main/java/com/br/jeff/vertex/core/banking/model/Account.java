package com.br.jeff.vertex.core.banking.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String accountNumber;

    @Column(nullable = false, length = 20)
    private String type; // CHECKING | SAVINGS

    @Column(nullable = false, length = 20)
    private String status; // ACTIVE | BLOCKED

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @PrePersist
    void defaults() {
        if (balance == null) balance = BigDecimal.ZERO;
        if (status == null) status = "ACTIVE";
    }
}