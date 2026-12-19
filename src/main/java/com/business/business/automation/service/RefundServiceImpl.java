
package com.business.business.automation.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.business.business.automation.dto.RefundRequestDTO;
import com.business.business.automation.entity.Order;
import com.business.business.automation.entity.RefundRequest;
import com.business.business.automation.repository.OrderRepository;
import com.business.business.automation.repository.RefundRepository;

@Service
@Transactional
public class RefundServiceImpl implements RefundService {

    private final RefundRepository refundRepository;
    private final OrderRepository orderRepository;

    public RefundServiceImpl(
            RefundRepository refundRepository,
            OrderRepository orderRepository) {

        this.refundRepository = refundRepository;
        this.orderRepository = orderRepository;
    }

    // 1. Create Refund
    @Override
    public RefundRequest createRefund(RefundRequestDTO request) {

        if (request.getOrderId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order ID is required"
            );
        }

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order not found"
                ));

        if (request.getRefundAmount() == null
                || request.getRefundAmount()
                    .compareTo(BigDecimal.ZERO) <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Refund amount must be greater than zero"
            );
        }

        if (request.getRefundAmount()
                .compareTo(order.getTotalAmount()) > 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Refund amount cannot exceed order total"
            );
        }

        if (request.getReason() == null
                || request.getReason().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Refund reason is required"
            );
        }

        List<String> activeStatuses = List.of(
                "REQUESTED", "APPROVED", "PROCESSED"
        );

        if (refundRepository.existsByOrderIdAndStatusIn(
                request.getOrderId(), activeStatuses)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "An active refund request already exists"
            );
        }

        RefundRequest refund = new RefundRequest();

        refund.setOrderId(request.getOrderId());
        refund.setRefundAmount(request.getRefundAmount());
        refund.setStatus("REQUESTED");

        return refundRepository.save(refund);
    }

    // 2. Get All Refunds
    @Override
    @Transactional(readOnly = true)
    public List<RefundRequest> getAllRefunds() {
        return refundRepository.findAll();
    }

    // 3. Get Refund By ID
    @Override
    @Transactional(readOnly = true)
    public RefundRequest getRefundById(Long id) {

        return refundRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Refund not found with ID: " + id
                ));
    }

    // 4. Get Refunds By Order ID
    @Override
    @Transactional(readOnly = true)
    public List<RefundRequest> getRefundsByOrderId(Long orderId) {

        return refundRepository.findByOrderId(orderId);
    }

    // 5. Get Refunds By Status
    @Override
    @Transactional(readOnly = true)
    public List<RefundRequest> getRefundsByStatus(String status) {

        return refundRepository.findByStatus(
                status.toUpperCase());
    }

    // 6. Approve Refund
    @Override
    public RefundRequest approveRefund(Long id, String remarks) {

        RefundRequest refund = getRefundById(id);

        validateRequestedStatus(refund);

        refund.setStatus("APPROVED");
        return refundRepository.save(refund);
    }

    // 7. Reject Refund
    @Override
    public RefundRequest rejectRefund(Long id, String remarks) {

        RefundRequest refund = getRefundById(id);

        validateRequestedStatus(refund);

        refund.setStatus("REJECTED");

        return refundRepository.save(refund);
    }

    // 8. Process Refund
    @Override
    public RefundRequest processRefund(Long id) {

        RefundRequest refund = getRefundById(id);

        if (!"APPROVED".equals(refund.getStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only approved refunds can be processed"
            );
        }

        refund.setStatus("PROCESSED");

        return refundRepository.save(refund);
    }

    // 9. Cancel Refund
    @Override
    public RefundRequest cancelRefund(Long id) {

        RefundRequest refund = getRefundById(id);

        if (!"REQUESTED".equals(refund.getStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only requested refunds can be cancelled"
            );
        }

        refund.setStatus("CANCELLED");

        return refundRepository.save(refund);
    }

    private void validateRequestedStatus(RefundRequest refund) {

        if (!"REQUESTED".equals(refund.getStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only requested refunds can be approved or rejected"
            );
        }
    }
}
