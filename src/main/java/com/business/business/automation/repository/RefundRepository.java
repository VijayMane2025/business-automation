
package com.business.business.automation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.business.business.automation.entity.RefundRequest;

@Repository
public interface RefundRepository
        extends JpaRepository<RefundRequest, Long> {

    List<RefundRequest> findByOrderId(Long orderId);

    List<RefundRequest> findByStatus(String status);

    boolean existsByOrderIdAndStatusIn(
            Long orderId,
            List<String> statuses
    );
}
