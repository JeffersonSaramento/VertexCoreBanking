package com.br.jeff.vertex.core.banking.controller;

import com.br.jeff.vertex.core.banking.dto.UserRequest;
import com.br.jeff.vertex.core.banking.dto.UserResponse;
import com.br.jeff.vertex.core.banking.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    //  =========================== GET

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponse> findAll(){
        return userService.findAll();
    }
    @GetMapping("/active")
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponse> findByActive(){
        return userService.findByActive();
    }
    @GetMapping("/deactivate")
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponse> findByDeactivate(){
        return userService.findByDeactivate();
    }
    @GetMapping("/name/{name}")
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponse> findByName(@PathVariable String name){return userService.findByName(name);}
    @GetMapping("/id/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse findById(@PathVariable UUID id){
        return userService.findById(id);
    }

    //  =========================== POST

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest request) {
        UserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //  =========================== PUT
    //  =========================== REMOVE
}
