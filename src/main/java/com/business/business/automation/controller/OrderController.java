
package com.business.business.automation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.business.business.automation.dto.OrderRequest;
import com.business.business.automation.dto.OrderStatusRequest;
import com.business.business.automation.entity.Order;
import com.business.business.automation.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // 1. Create Order
    @PostMapping
    public ResponseEntity<Order> createOrder(
            @RequestBody OrderRequest request) {

        Order order = orderService.createOrder(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(order);
    }

    // 2. Get All Orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {

        return ResponseEntity.ok(
                orderService.getAllOrders());
    }

    // 3. Get Order By ID
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderService.getOrderById(id));
    }

    // 4. Get Orders By Buyer ID
    @GetMapping("/buyer/{buyerId}")
    public ResponseEntity<List<Order>> getOrdersByBuyerId(
            @PathVariable Long buyerId) {

        return ResponseEntity.ok(
                orderService.getOrdersByBuyerId(buyerId));
    }

    // 5. Get Orders By Seller ID
    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<List<Order>> getOrdersBySellerId(
            @PathVariable Long sellerId) {

        return ResponseEntity.ok(
                orderService.getOrdersBySellerId(sellerId));
    }

    // 6. Update Order
    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(
            @PathVariable Long id,
            @RequestBody OrderRequest request) {

        return ResponseEntity.ok(
                orderService.updateOrder(id, request));
    }

    // 7. Update Order Status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(
            @PathVariable Long id,
            @RequestBody OrderStatusRequest request) {

        return ResponseEntity.ok(
                orderService.updateOrderStatus(
                        id, request.getOrderStatus()));
    }

    // 8. Cancel Order
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<Order> cancelOrder(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                orderService.cancelOrder(id));
    }
}
