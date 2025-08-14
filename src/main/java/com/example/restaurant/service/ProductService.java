package com.example.restaurant.service;

import com.example.restaurant.domain.Product;
import com.example.restaurant.domain.Restaurant;
import com.example.restaurant.dto.ProductRequest;
import com.example.restaurant.repository.ProductRepository;
import com.example.restaurant.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepo;
    private final RestaurantRepository restaurantRepo;
    private final TenantService tenantService;

    public ProductService(ProductRepository productRepo, RestaurantRepository restaurantRepo, TenantService tenantService) {
        this.productRepo = productRepo;
        this.restaurantRepo = restaurantRepo;
        this.tenantService = tenantService;
    }

    public List<Product> list() {
        Long rid = tenantService.currentRestaurantId();
        return productRepo.findAll().stream().filter(p -> p.getRestaurant() != null && p.getRestaurant().getId().equals(rid)).toList();
    }

    public Product create(ProductRequest req) {
        Long rid = tenantService.currentRestaurantId();
        Restaurant r = restaurantRepo.findById(rid).orElseThrow();
        Product p = Product.builder()
                .name(req.name()).description(req.description())
                .price(req.price()).stockQuantity(req.stockQuantity())
                .restaurant(r).build();
        return productRepo.save(p);
    }
}
