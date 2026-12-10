package com.business.business.automation.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.business.business.automation.dto.BuyerRequest;
import com.business.business.automation.entity.Buyer;
import com.business.business.automation.service.BuyerService;

@RestController
@RequestMapping("/api/buyers")
public class BuyerController {

    private final BuyerService buyerService;

    public BuyerController(BuyerService buyerService) {
        this.buyerService = buyerService;
    }

    @PostMapping
    public ResponseEntity<Buyer> createBuyer(
            @Valid @RequestBody BuyerRequest request) {

        Buyer buyer = buyerService.createBuyer(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(buyer);
    }

    @GetMapping
    public ResponseEntity<List<Buyer>> getAllBuyers() {
        return ResponseEntity.ok(buyerService.getAllBuyers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Buyer> getBuyerById(@PathVariable Long id) {
        return ResponseEntity.ok(buyerService.getBuyerById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Buyer> updateBuyer(
            @PathVariable Long id,
            @Valid @RequestBody BuyerRequest request) {

        return ResponseEntity.ok(buyerService.updateBuyer(id, request));
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Buyer> deactivateBuyer(@PathVariable Long id) {
        return ResponseEntity.ok(buyerService.deactivateBuyer(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBuyer(@PathVariable Long id) {
        buyerService.deleteBuyer(id);
        return ResponseEntity.noContent().build();
    }
}

