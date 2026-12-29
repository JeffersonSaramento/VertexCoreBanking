package com.br.jeff.vertex.core.banking.controller;

import com.br.jeff.vertex.core.banking.dto.AccountRequest;
import com.br.jeff.vertex.core.banking.dto.AccountResponse;
import com.br.jeff.vertex.core.banking.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    //  =========================== GET

    @GetMapping("/user/{userId}")
    public List<AccountResponse> findByUserId(@PathVariable("userId") UUID userId) {
        return accountService.findByUserId(userId);
    }
    @GetMapping("/{id}")
    public AccountResponse findById(@PathVariable Long id) {
        return accountService.findById(id);
    }
    @GetMapping("/{id}/balance")
    public BigDecimal getBalance(@PathVariable Long id) {
        return accountService.getBalance(id);
    }

    //  =========================== POST

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(@RequestBody @Valid AccountRequest request) {
        AccountResponse response = accountService.createAccount(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //  =========================== PUT

    @PutMapping("/{id}")
    public ResponseEntity<AccountResponse> updateAccount(@PathVariable Long id, @RequestBody @Valid AccountRequest request) {
        AccountResponse response = accountService.updateAccount(id,request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //  =========================== REMOVE

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable Long id) {
        accountService.deleteAccount(id);
        return ResponseEntity.noContent().build(); // HTTP 204
    }
}
