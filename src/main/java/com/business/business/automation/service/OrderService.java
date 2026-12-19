
package com.business.business.automation.service;

import java.util.List;

import com.business.business.automation.dto.OrderRequest;
import com.business.business.automation.entity.Order;

public interface OrderService {

    Order createOrder(OrderRequest request);

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    List<Order> getOrdersByBuyerId(Long buyerId);

    List<Order> getOrdersBySellerId(Long sellerId);

    Order updateOrder(Long id, OrderRequest request);

    Order updateOrderStatus(Long id, String status);

    Order cancelOrder(Long id);
}
