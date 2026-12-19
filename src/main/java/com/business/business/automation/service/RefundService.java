
package com.business.business.automation.service;

import java.util.List;

import com.business.business.automation.dto.RefundRequestDTO;
import com.business.business.automation.entity.RefundRequest;

public interface RefundService {

    RefundRequest createRefund(RefundRequestDTO request);

    List<RefundRequest> getAllRefunds();

    RefundRequest getRefundById(Long id);

    List<RefundRequest> getRefundsByOrderId(Long orderId);

    List<RefundRequest> getRefundsByStatus(String status);

    RefundRequest approveRefund(Long id, String remarks);

    RefundRequest rejectRefund(Long id, String remarks);

    RefundRequest processRefund(Long id);

    RefundRequest cancelRefund(Long id);
}
