package com.br.jeff.vertex.core.banking.mapper;

import com.br.jeff.vertex.core.banking.dto.AccountResponse;
import com.br.jeff.vertex.core.banking.model.Account;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class AccountMapper {
    public static AccountResponse toResponse(Account account) {
        AccountResponse response = new AccountResponse();
        response.setId(account.getId());
        response.setAccountNumber(account.getAccountNumber());
        response.setType(account.getType());
        response.setStatus(account.getStatus());
        response.setBalance(account.getBalance());
        if (account.getUser() != null) {
            response.setUserId(account.getUser().getId());
        }
        return response;
    }
}
