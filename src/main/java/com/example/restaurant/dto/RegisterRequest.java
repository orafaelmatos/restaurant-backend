package com.example.restaurant.dto;

public record RegisterRequest(String restaurantName, String ownerName, String email, String password) {}
