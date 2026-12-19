
package com.business.business.automation.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.business.business.automation.entity.Order;

@Repository
public interface OrderRepository
        extends JpaRepository<Order, Long> {

    List<Order> findByBuyerId(Long buyerId);

    List<Order> findBySellerId(Long sellerId);

    List<Order> findByProductId(Long productId);

    List<Order> findByOrderStatus(String orderStatus);

}
