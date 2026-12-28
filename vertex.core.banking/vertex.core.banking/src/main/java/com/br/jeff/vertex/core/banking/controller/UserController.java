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
    public List<UserResponse> findAll() {
        return userService.findAll();
    }
    @GetMapping("/active")
    public List<UserResponse> findByActive(){
        return userService.findByActive();
    }
    @GetMapping("/deactivate")
    public List<UserResponse> findByDeactivate(){
        return userService.findByDeactivate();
    }
    @GetMapping("/name/{name}")
    public List<UserResponse> findByName(@PathVariable String name) {
        return userService.findByName(name);
    }
    @GetMapping("/id/{id}")
    public UserResponse findById(@PathVariable UUID id){
        return userService.findById(id);
    }

    //  =========================== POST

    @PostMapping
    public ResponseEntity<UserResponse> create(@Valid @RequestBody UserRequest request) {
        UserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //  =========================== PUT

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@Valid @RequestBody UserRequest request, @PathVariable UUID id) {
        UserResponse response = userService.update(request, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //  =========================== REMOVE

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void desactivate(@PathVariable UUID id){
        userService.desactivate(id);
    }


}
