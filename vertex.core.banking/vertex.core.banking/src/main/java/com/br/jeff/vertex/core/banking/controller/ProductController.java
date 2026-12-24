package com.br.jeff.vertex.core.banking.controller;
import com.br.jeff.vertex.core.banking.dto.ProductRequest;
import com.br.jeff.vertex.core.banking.dto.ProductResponse;
import com.br.jeff.vertex.core.banking.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    //  =========================== GET

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> findAll(){
        return productService.findAll();
    }
    @GetMapping("/active")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> findByActive(){
        return productService.findByActive();
    }
    @GetMapping("/deactivate")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> findByDeactivate(){
        return productService.findByDeactivate();
    }
    @GetMapping("/name/{name}")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> findByName(@PathVariable String name){
        return productService.findByName(name);
    }
    @GetMapping("/category/{category}")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> findByCategory(@PathVariable String category){
        return productService.findByCategory(category);
    }
    @GetMapping("/code/{code}")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> findByCode(@PathVariable String code){
        return productService.findByCode(code);
    }
    @GetMapping("/id/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductResponse findById(@PathVariable UUID id){
        return productService.findById(id);
    }

    //  =========================== POST

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
        ProductResponse response = productService.createProduct(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //  =========================== PUT

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ProductResponse> update(@Valid @RequestBody ProductRequest request,@PathVariable UUID id) {
        ProductResponse response = productService.update(request, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //  =========================== REMOVE

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void desactivate(@PathVariable UUID id){
        productService.desactivate(id);
    }


}
