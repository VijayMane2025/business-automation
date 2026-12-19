
package com.business.business.automation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.business.business.automation.dto.RefundDecisionDTO;
import com.business.business.automation.dto.RefundRequestDTO;
import com.business.business.automation.entity.RefundRequest;
import com.business.business.automation.service.RefundService;

@RestController
@RequestMapping("/api/refunds")
public class RefundController {

    private final RefundService refundService;

    public RefundController(RefundService refundService) {
        this.refundService = refundService;
    }

    // 1. Create Refund Request
    @PostMapping
    public ResponseEntity<RefundRequest> createRefund(
            @RequestBody RefundRequestDTO request) {

        RefundRequest refund = refundService.createRefund(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(refund);
    }

    // 2. Get All Refund Requests
    @GetMapping
    public ResponseEntity<List<RefundRequest>> getAllRefunds() {

        return ResponseEntity.ok(
                refundService.getAllRefunds());
    }

    // 3. Get Refund By ID
    @GetMapping("/{id}")
    public ResponseEntity<RefundRequest> getRefundById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                refundService.getRefundById(id));
    }

    // 4. Get Refunds By Order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<RefundRequest>> getRefundsByOrderId(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                refundService.getRefundsByOrderId(orderId));
    }

    // 5. Get Refunds By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<RefundRequest>> getRefundsByStatus(
            @PathVariable String status) {

        return ResponseEntity.ok(
                refundService.getRefundsByStatus(status));
    }

    // 6. Approve Refund
    @PatchMapping("/{id}/approve")
    public ResponseEntity<RefundRequest> approveRefund(
            @PathVariable Long id,
            @RequestBody RefundDecisionDTO request) {

        return ResponseEntity.ok(
                refundService.approveRefund(
                        id, request.getAdminRemarks()));
    }

    // 7. Reject Refund
    @PatchMapping("/{id}/reject")
    public ResponseEntity<RefundRequest> rejectRefund(
            @PathVariable Long id,
            @RequestBody RefundDecisionDTO request) {

        return ResponseEntity.ok(
                refundService.rejectRefund(
                        id, request.getAdminRemarks()));
    }

    // 8. Process Refund
    @PatchMapping("/{id}/process")
    public ResponseEntity<RefundRequest> processRefund(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                refundService.processRefund(id));
    }

    // 9. Cancel Refund Request
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<RefundRequest> cancelRefund(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                refundService.cancelRefund(id));
    }
}
