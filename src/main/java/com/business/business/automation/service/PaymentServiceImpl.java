
package com.business.business.automation.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.business.business.automation.dto.PaymentRequest;
import com.business.business.automation.entity.Order;
import com.business.business.automation.entity.Payment;
import com.business.business.automation.repository.OrderRepository;
import com.business.business.automation.repository.PaymentRepository;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository,
            OrderRepository orderRepository) {

        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    // 1. Create Payment
    @Override
    public Payment createPayment(PaymentRequest request) {

        if (request.getOrderId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order ID is required");
        }

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found"));

        if (request.getAmount() == null
                || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Payment amount must be greater than zero");
        }

        if (request.getAmount().compareTo(order.getTotalAmount()) != 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Payment amount must match order total");
        }

        if (request.getPaymentMethod() == null
                || !List.of("UPI", "CARD", "NET_BANKING",
                        "WALLET", "COD")
                    .contains(request.getPaymentMethod().toUpperCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid payment method");
        }

        if ("CANCELLED".equals(order.getOrderStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot pay for a cancelled order");
        }

        if ("PAID".equals(order.getPaymentStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Order is already paid");
        }

        boolean paymentExists =
                paymentRepository.existsByOrderIdAndPaymentStatusIn(
                        request.getOrderId(),
                        List.of("INITIATED", "SUCCESS"));

        if (paymentExists) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Payment already exists for this order");
        }

        Payment payment = new Payment();

        payment.setOrderId(request.getOrderId());
        payment.setPaymentReference(request.getPaymentReference());
        payment.setPaymentMethod(
                request.getPaymentMethod().toUpperCase());
        payment.setAmount(request.getAmount());
        payment.setPaymentStatus("INITIATED");

        return paymentRepository.save(payment);
    }

    // 2. Get All Payments
    @Override
    @Transactional(readOnly = true)
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // 3. Get Payment By ID
    @Override
    @Transactional(readOnly = true)
    public Payment getPaymentById(Long id) {

        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Payment not found with ID: " + id));
    }

    // 4. Get Payments By Order ID
    @Override
    @Transactional(readOnly = true)
    public List<Payment> getPaymentsByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId);
    }

    // 5. Get Payments By Status
    @Override
    @Transactional(readOnly = true)
    public List<Payment> getPaymentsByStatus(String status) {
        return paymentRepository.findByPaymentStatus(
                status.toUpperCase());
    }

    // 6. Update Payment Status
    @Override
    public Payment updatePaymentStatus(Long id, String status) {

        Payment payment = getPaymentById(id);

        if (!"INITIATED".equals(payment.getPaymentStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only initiated payments can be updated");
        }

        if (status == null
                || !List.of("SUCCESS", "FAILED")
                    .contains(status.toUpperCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid payment status");
        }

        Order order = orderRepository.findById(payment.getOrderId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found"));

        payment.setPaymentStatus(status.toUpperCase());

        if ("SUCCESS".equalsIgnoreCase(status)) {
            payment.setPaymentDate(LocalDateTime.now());
            order.setPaymentStatus("PAID");
        } else {
            order.setPaymentStatus("FAILED");
        }

        orderRepository.save(order);

        return paymentRepository.save(payment);
    }

    // 7. Cancel Payment
    @Override
    public Payment cancelPayment(Long id) {

        Payment payment = getPaymentById(id);

        if (!"INITIATED".equals(payment.getPaymentStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Only initiated payments can be cancelled");
        }

        payment.setPaymentStatus("CANCELLED");

        return paymentRepository.save(payment);
    }

    // 8. Get Payments By Payment Method
    @Override
    @Transactional(readOnly = true)
    public List<Payment> getPaymentsByMethod(String method) {

        return paymentRepository.findByPaymentMethod(
                method.toUpperCase());
    }
}
