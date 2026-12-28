package com.br.jeff.vertex.core.banking.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserRequest {
    private String nome;
    private String email;
    private String document_number;
    private String password_hash;
}
