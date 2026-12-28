package com.br.jeff.vertex.core.banking.service;

import com.br.jeff.vertex.core.banking.dto.ProductRequest;
import com.br.jeff.vertex.core.banking.dto.ProductResponse;
import com.br.jeff.vertex.core.banking.dto.UserRequest;
import com.br.jeff.vertex.core.banking.dto.UserResponse;
import com.br.jeff.vertex.core.banking.model.Product;
import com.br.jeff.vertex.core.banking.model.User;
import com.br.jeff.vertex.core.banking.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setStatus(user.isStatus() ? "ACTIVE" : "INACTIVE");
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }

    //  =========================== GET

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findByActive(){
        return userRepository.findByStatusTrue()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findByDeactivate(){
        return userRepository.findByStatusFalse()
                .stream()
                .map(this::toResponse)
                .toList();
    }


    @Transactional(readOnly = true)
    public UserResponse findById(UUID id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found " + id));
        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findByName(String name){
        return userRepository.findByFullNameContainingIgnoreCase(name)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    //  =========================== POST

    @Transactional
    public UserResponse createUser(UserRequest request) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFullName(request.getNome());
        user.setPasswordHash(request.getPassword_hash());
        user.setNumber(request.getDocument_number());

        User saved = userRepository.save(user);

        UserResponse response = new UserResponse();
        response.setId(saved.getId());
        response.setFullName(saved.getFullName());
        response.setEmail(saved.getEmail());
        response.setNumber(saved.getNumber());
        response.setRole(saved.getRole());
        response.setCreatedAt(saved.getCreatedAt());

        return response;
    }

    //  =========================== PUT

    //  =========================== Remove
}