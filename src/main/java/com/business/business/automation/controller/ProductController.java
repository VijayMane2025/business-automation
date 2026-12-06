package com.business.business.automation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.business.business.automation.dto.ProductRequest;
import com.business.business.automation.dto.ProductResponse;
import com.business.business.automation.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> addProduct(
            @RequestBody ProductRequest request) {

        ProductResponse response =
                productService.addProduct(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<?> getAllProducts() {

        return ResponseEntity.ok(
                productService.getAllProducts());
    }
}