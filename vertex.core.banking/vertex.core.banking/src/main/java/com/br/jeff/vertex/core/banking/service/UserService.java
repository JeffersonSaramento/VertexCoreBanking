package com.br.jeff.vertex.core.banking.service;


import com.br.jeff.vertex.core.banking.dto.UserRequest;
import com.br.jeff.vertex.core.banking.dto.UserResponse;
import com.br.jeff.vertex.core.banking.exception.ConflictException;
import com.br.jeff.vertex.core.banking.exception.ResourceNotFoundException;
import com.br.jeff.vertex.core.banking.mapper.UserMapper;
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

    //  =========================== GET

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findByActive(){
        return userRepository.findByStatusTrue()
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findByDeactivate(){
        return userRepository.findByStatusFalse()
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }


    @Transactional(readOnly = true)
    public UserResponse findById(UUID id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found " + id));
        return UserMapper.toResponse(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findByName(String name){
        return userRepository.findByFullNameContainingIgnoreCase(name)
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    //  =========================== POST

    @Transactional
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already registered: " + request.getEmail());
        }
        if (userRepository.existsByNumber(request.getDocument_number())) {
            throw new ConflictException("Document already registered: " + request.getDocument_number());
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setFullName(request.getNome());
        user.setPasswordHash(request.getPassword_hash());
        user.setNumber(request.getDocument_number());

        userRepository.save(user);

        return UserMapper.toResponse(user);
    }

    //  =========================== PUT

    public UserResponse update(UserRequest request, UUID id){
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found " + id));
        user.setEmail(request.getEmail());
        user.setFullName(request.getNome());
        user.setPasswordHash(request.getPassword_hash());
        user.setNumber(request.getDocument_number());

        userRepository.save(user);

        return UserMapper.toResponse(user);

    }

    //  =========================== Remove

    public void desactivate(UUID id){
        User user = userRepository.findById(id) .orElseThrow(() -> new ResourceNotFoundException("User not found " + id));
        user.setStatus(false);
        userRepository.save(user);
    }
}