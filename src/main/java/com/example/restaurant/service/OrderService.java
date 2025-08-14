package com.example.restaurant.service;

import com.example.restaurant.domain.*;
import com.example.restaurant.domain.enums.OrderStatus;
import com.example.restaurant.dto.CreateOrderRequest;
import com.example.restaurant.dto.OrderItemRequest;
import com.example.restaurant.repository.OrderRepository;
import com.example.restaurant.repository.ProductRepository;
import com.example.restaurant.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final RestaurantRepository restaurantRepo;
    private final TenantService tenantService;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo, RestaurantRepository restaurantRepo, TenantService tenantService) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.restaurantRepo = restaurantRepo;
        this.tenantService = tenantService;
    }

    public Order create(CreateOrderRequest req) {
        Long rid = tenantService.currentRestaurantId();
        Restaurant r = restaurantRepo.findById(rid).orElseThrow();

        Order order = Order.builder()
                .tableNumber(req.tableNumber())
                .customerName(req.customerName())
                .status(OrderStatus.PENDING)
                .restaurant(r)
                .build();

        List<OrderItem> items = new ArrayList<>();
        for (OrderItemRequest it : req.items()) {
            Product p = productRepo.findById(it.productId()).orElseThrow();
            OrderItem oi = OrderItem.builder()
                    .order(order)
                    .product(p)
                    .quantity(it.quantity())
                    .price(p.getPrice())
                    .build();
            items.add(oi);
            // decrease stock
            p.setStockQuantity(Math.max(0, p.getStockQuantity() - it.quantity()));
        }
        order.setItems(items);
        return orderRepo.save(order);
    }

    public List<Order> list(OrderStatus status) {
        Long rid = tenantService.currentRestaurantId();
        return orderRepo.findAll().stream()
                .filter(o -> o.getRestaurant() != null && o.getRestaurant().getId().equals(rid))
                .filter(o -> status == null || o.getStatus() == status)
                .toList();
    }

    public Order updateStatus(Long id, OrderStatus status) {
        Order o = orderRepo.findById(id).orElseThrow();
        o.setStatus(status);
        return orderRepo.save(o);
    }
}
