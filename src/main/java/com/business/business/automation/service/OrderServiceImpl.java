
package com.business.business.automation.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.business.business.automation.dto.OrderRequest;
import com.business.business.automation.entity.Order;
import com.business.business.automation.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order createOrder(OrderRequest request) {

        validateOrder(request);

        Order order = new Order();

        order.setBuyerId(request.getBuyerId());
        order.setSellerId(request.getSellerId());
        order.setProductId(request.getProductId());
        order.setCampaignId(request.getCampaignId());
        order.setQuantity(request.getQuantity());

        BigDecimal total = request.getUnitPrice()
                .multiply(BigDecimal.valueOf(request.getQuantity()));

        order.setTotalAmount(total);
        order.setOrderStatus("PENDING");
        order.setPaymentStatus("PENDING");

        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order not found with ID: " + id
                ));
    }

    @Override
    public List<Order> getOrdersByBuyerId(Long buyerId) {
        return orderRepository.findByBuyerId(buyerId);
    }

    @Override
    public List<Order> getOrdersBySellerId(Long sellerId) {
        return orderRepository.findBySellerId(sellerId);
    }

    @Override
    public Order updateOrder(Long id, OrderRequest request) {

        validateOrder(request);

        Order order = getOrderById(id);

        if ("CANCELLED".equals(order.getOrderStatus())
                || "DELIVERED".equals(order.getOrderStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cancelled or delivered orders cannot be updated"
            );
        }

        order.setBuyerId(request.getBuyerId());
        order.setSellerId(request.getSellerId());
        order.setProductId(request.getProductId());
        order.setCampaignId(request.getCampaignId());
        order.setQuantity(request.getQuantity());

        BigDecimal total = request.getUnitPrice()
                .multiply(BigDecimal.valueOf(request.getQuantity()));

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    @Override
    public Order updateOrderStatus(Long id, String status) {

        Order order = getOrderById(id);

        List<String> validStatuses = List.of(
                "PENDING",
                "CONFIRMED",
                "PROCESSING",
                "SHIPPED",
                "DELIVERED",
                "CANCELLED"
        );

        if (status == null
                || !validStatuses.contains(status.toUpperCase())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid order status"
            );
        }

        if ("CANCELLED".equals(order.getOrderStatus())
                || "DELIVERED".equals(order.getOrderStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order is already in a final status"
            );
        }

        order.setOrderStatus(status.toUpperCase());

        return orderRepository.save(order);
    }

    @Override
    public Order cancelOrder(Long id) {

        Order order = getOrderById(id);

        if ("DELIVERED".equals(order.getOrderStatus())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Delivered order cannot be cancelled"
            );
        }

        if ("CANCELLED".equals(order.getOrderStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order is already cancelled"
            );
        }

        order.setOrderStatus("CANCELLED");

        return orderRepository.save(order);
    }

    private void validateOrder(OrderRequest request) {

        if (request.getBuyerId() == null
                || request.getSellerId() == null
                || request.getProductId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Buyer ID, Seller ID and Product ID are required"
            );
        }

        if (request.getQuantity() == null
                || request.getQuantity() <= 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be greater than zero"
            );
        }

        if (request.getUnitPrice() == null
                || request.getUnitPrice().compareTo(BigDecimal.ZERO) < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unit price cannot be negative or null"
            );
        }
    }
}
