package com.example.restaurant.dto;

import java.math.BigDecimal;

public record ProductRequest(String name, String description, BigDecimal price, Integer stockQuantity) {}
