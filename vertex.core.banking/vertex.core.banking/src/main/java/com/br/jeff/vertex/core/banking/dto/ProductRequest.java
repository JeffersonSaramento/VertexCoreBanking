package com.br.jeff.vertex.core.banking.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class ProductRequest {

    @NotBlank(message = "This code necessary")
    @Size(max = 40)
    private String code;

    @NotBlank(message = "This name necessary")
    @Size(max = 120)
    private String name;

    @Size(max = 500)
    private String description;

    @NotBlank(message = "This category necessary")
    @Size(max = 50)
    private String category;

    @NotNull(message = "This price necessary")
    @DecimalMin(value = "0.01", message = "This price must higher thank zero")
    private BigDecimal price;

    @NotBlank(message = "This coin is required")
    @Size(min = 3, max = 3, message = "This coin must 3 words (ex: BRL)")
    private String currency;
}
