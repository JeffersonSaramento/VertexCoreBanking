package com.br.jeff.vertex.core.banking.service;

import com.br.jeff.vertex.core.banking.dto.AccountRequest;
import com.br.jeff.vertex.core.banking.dto.AccountResponse;
import com.br.jeff.vertex.core.banking.exception.ConflictException;
import com.br.jeff.vertex.core.banking.exception.ResourceNotFoundException;
import com.br.jeff.vertex.core.banking.mapper.AccountMapper;
import com.br.jeff.vertex.core.banking.model.Account;
import com.br.jeff.vertex.core.banking.model.User;
import com.br.jeff.vertex.core.banking.repository.AccountRepository;
import com.br.jeff.vertex.core.banking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<AccountResponse> findByUserId(UUID userId) {
        return accountRepository.findByUser_Id(userId)
                .stream()
                .map(AccountMapper::toResponse)
                .toList();
    }
    @Transactional(readOnly = true)
    public AccountResponse findById(Long id) {
        return accountRepository.findById(id)
                .map(AccountMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Conta não encontrada"));
    }
    @Transactional(readOnly = true)
    public BigDecimal getBalance(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conta não encontrada"));
        return account.getBalance();
    }
    @Transactional
    public AccountResponse createAccount(AccountRequest request){
        if (accountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new ConflictException("Já existe uma conta com esse número");
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

        Account account = Account.builder()
                .accountNumber(request.getAccountNumber()) // ou gerado no service
                .type(request.getType())
                .status("ACTIVE")
                .balance(BigDecimal.ZERO)
                .user(user)
                .build();
        Account saved = accountRepository.save(account);
        return AccountMapper.toResponse(saved);
    }

    @Transactional
    public AccountResponse updateAccount(Long id, AccountRequest request) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conta não encontrada"));

        if (request.getType() != null && !request.getType().isBlank()) {
            account.setType(request.getType());
        }
        Account updated = accountRepository.save(account);
        return AccountMapper.toResponse(updated);
    }

    @Transactional
    public void deleteAccount(Long id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conta não encontrada"));

        if (account.getBalance() != null && account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new ConflictException("Não é possível encerrar conta com saldo diferente de zero");
        }

        account.setStatus("CLOSED");
        accountRepository.save(account);
    }
}