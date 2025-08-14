package com.example.restaurant.controller;

import com.example.restaurant.domain.Order;
import com.example.restaurant.domain.enums.OrderStatus;
import com.example.restaurant.dto.CreateOrderRequest;
import com.example.restaurant.dto.UpdateOrderStatusRequest;
import com.example.restaurant.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody CreateOrderRequest req) {
        return ResponseEntity.ok(orderService.create(req));
    }

    @GetMapping
    public ResponseEntity<List<Order>> list(@RequestParam(required = false) String status) {
        OrderStatus st = status != null ? OrderStatus.valueOf(status) : null;
        return ResponseEntity.ok(orderService.list(st));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestBody UpdateOrderStatusRequest req) {
        return ResponseEntity.ok(orderService.updateStatus(id, OrderStatus.valueOf(req.status())));
    }
}
