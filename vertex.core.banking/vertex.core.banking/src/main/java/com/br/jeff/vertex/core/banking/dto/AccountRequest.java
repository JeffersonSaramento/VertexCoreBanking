package com.br.jeff.vertex.core.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRequest {

    @NotNull(message = "ID is Required")
    private UUID userId;

    @NotBlank(message = "type Account is required")
    private String type; // CHECKING ou SAVINGS

    @Size(min = 3, max = 3, message = "Only 3 words (ex.: BRL)")
    private String currency;

    @NotBlank(message = "This Number required")
    @Size(max = 20, message = "A number is limited in 20 words")
    private String accountNumber;
}