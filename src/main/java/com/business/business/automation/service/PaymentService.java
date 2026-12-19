
package com.business.business.automation.service;

import java.util.List;

import com.business.business.automation.dto.PaymentRequest;
import com.business.business.automation.entity.Payment;

public interface PaymentService {

    Payment createPayment(PaymentRequest request);

    List<Payment> getAllPayments();

    Payment getPaymentById(Long id);

    List<Payment> getPaymentsByOrderId(Long orderId);

    List<Payment> getPaymentsByStatus(String status);

    Payment updatePaymentStatus(Long id, String status);

    Payment cancelPayment(Long id);

    List<Payment> getPaymentsByMethod(String method);
}
