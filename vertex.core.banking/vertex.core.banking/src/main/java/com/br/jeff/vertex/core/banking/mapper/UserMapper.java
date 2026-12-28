package com.br.jeff.vertex.core.banking.mapper;

import com.br.jeff.vertex.core.banking.dto.UserResponse;
import com.br.jeff.vertex.core.banking.model.User;

public class UserMapper {
    public static UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setNumber(user.getNumber());
        response.setRole(user.getRole());
        response.setStatus(user.isStatus() ? "ACTIVE" : "INACTIVE");
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }
}
