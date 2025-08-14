package com.example.restaurant.dto;

import java.math.BigDecimal;

public record PaymentRequest(Long orderId, String paymentMethod, BigDecimal amount) {}
