package com.br.jeff.vertex.core.banking.mapper;

import com.br.jeff.vertex.core.banking.dto.ProductResponse;
import com.br.jeff.vertex.core.banking.model.Product;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ProductMapper {
    public static ProductResponse toResponse(Product saved) {
        ProductResponse response = new ProductResponse();
        response.setId(saved.getId());
        response.setCode(saved.getCode());
        response.setName(saved.getName());
        response.setDescription(saved.getDescription());
        response.setCategory(saved.getCategory());
        response.setPrice(saved.getPrice());
        response.setCurrency(saved.getCurrency());
        response.setActive(saved.isActive());
        return response;
    }
}
