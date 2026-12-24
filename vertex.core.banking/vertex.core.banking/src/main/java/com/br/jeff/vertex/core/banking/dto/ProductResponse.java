package com.br.jeff.vertex.core.banking.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class ProductResponse {
    private UUID id;
    private String code;
    private String name;
    private String description;
    private String category;
    private BigDecimal price;
    private String currency;
    private boolean active;
}

