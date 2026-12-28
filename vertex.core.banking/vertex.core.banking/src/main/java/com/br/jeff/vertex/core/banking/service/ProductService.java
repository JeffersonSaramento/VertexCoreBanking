package com.br.jeff.vertex.core.banking.service;

import com.br.jeff.vertex.core.banking.dto.ProductRequest;
import com.br.jeff.vertex.core.banking.dto.ProductResponse;
import com.br.jeff.vertex.core.banking.exception.ResourceNotFoundException;
import com.br.jeff.vertex.core.banking.mapper.ProductMapper;
import com.br.jeff.vertex.core.banking.model.Product;
import com.br.jeff.vertex.core.banking.repository.ProductRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository; // this variable used for Connexion Postgres

    //  =========================== GET

    @Transactional(readOnly = true)
    public List<ProductResponse> findAll(){
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findByActive(){
        return productRepository.findByActiveTrue()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findByDeactivate(){
        return productRepository.findByActiveFalse()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findByCode(String code){
        return productRepository.findByCodeIgnoreCase(code)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProductResponse findById(UUID id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found " + id));
        return ProductMapper.toResponse(product);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findByName(String name){
        return productRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findByCategory(String category){
        return productRepository.findByCategory(category)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    //  =========================== POST

    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        product.setCode(request.getCode());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());
        product.setPrice(request.getPrice());
        product.setCurrency(request.getCurrency().toUpperCase());
        product.setActive(true);

        productRepository.save(product);

        return ProductMapper.toResponse(product);
    }



    //  =========================== PUT

    public ProductResponse update(ProductRequest request, UUID id) {
        Product product = productRepository.findById(id) .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setCode(request.getCode());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setCategory(request.getCategory());
        product.setPrice(request.getPrice());
        product.setCurrency(request.getCurrency().toUpperCase());
        product.setActive(true);

        productRepository.save(product);

        return ProductMapper.toResponse(product);
    }

    //  =========================== Remove

    public void desactivate(UUID id){
        Product product = productRepository.findById(id) .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        product.setActive(false);
        productRepository.save(product);
    }
}
