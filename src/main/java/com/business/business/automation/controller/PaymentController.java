
package com.business.business.automation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.business.business.automation.dto.PaymentRequest;
import com.business.business.automation.dto.PaymentStatusRequest;
import com.business.business.automation.entity.Payment;
import com.business.business.automation.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // 1. Create Payment
    @PostMapping
    public ResponseEntity<Payment> createPayment(
            @RequestBody PaymentRequest request) {

        Payment payment = paymentService.createPayment(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(payment);
    }

    // 2. Get All Payments
    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {

        return ResponseEntity.ok(
                paymentService.getAllPayments());
    }

    // 3. Get Payment By ID
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                paymentService.getPaymentById(id));
    }

    // 4. Get Payments By Order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Payment>> getPaymentsByOrderId(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                paymentService.getPaymentsByOrderId(orderId));
    }

    // 5. Get Payments By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Payment>> getPaymentsByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(
                paymentService.getPaymentsByStatus(status));
    }

    // 6. Update Payment Status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Payment> updatePaymentStatus(
            @PathVariable Long id,
            @RequestBody PaymentStatusRequest request) {

        return ResponseEntity.ok(
                paymentService.updatePaymentStatus(
                        id, request.getPaymentStatus()));
    }

    // 7. Cancel Payment
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Payment> cancelPayment(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                paymentService.cancelPayment(id));
    }

    // 8. Get Payments By Payment Method
    @GetMapping("/method/{method}")
    public ResponseEntity<List<Payment>> getPaymentsByMethod(
            @PathVariable String method) {

        return ResponseEntity.ok(
                paymentService.getPaymentsByMethod(method));
    }
}
