package com.business.business.automation.controller;


import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.business.business.automation.dto.SellerRequest;
import com.business.business.automation.dto.SellerResponse;
import com.business.business.automation.service.SellerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sellers")
public class SellerController {

    private final SellerService sellerService;

    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }

    // Create seller
    @PostMapping
    public ResponseEntity<SellerResponse> createSeller(
            @Valid @RequestBody SellerRequest request) {

        SellerResponse response =
                sellerService.createSeller(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all sellers
    @GetMapping
    public ResponseEntity<List<SellerResponse>> getAllSellers() {

        return ResponseEntity.ok(
                sellerService.getAllSellers()
        );
    }

    // Get seller by ID
    @GetMapping("/{id}")
    public ResponseEntity<SellerResponse> getSellerById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                sellerService.getSellerById(id)
        );
    }

    // Update seller
    @PutMapping("/{id}")
    public ResponseEntity<SellerResponse> updateSeller(
            @PathVariable Long id,
            @Valid @RequestBody SellerRequest request) {

        return ResponseEntity.ok(
                sellerService.updateSeller(id, request)
        );
    }

    // Deactivate seller
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<SellerResponse> deactivateSeller(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                sellerService.deactivateSeller(id)
        );
    }
}
