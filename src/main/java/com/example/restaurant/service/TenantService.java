package com.example.restaurant.service;

import com.example.restaurant.security.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

@Service
public class TenantService {

    private final HttpServletRequest request;
    private final JwtService jwtService;

    public TenantService(HttpServletRequest request, JwtService jwtService) {
        this.request = request;
        this.jwtService = jwtService;
    }

    public Long currentRestaurantId() {
        String auth = request.getHeader("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) throw new RuntimeException("No token");
        String token = auth.substring(7);
        return jwtService.getClaim(token, claims -> claims.get("rid", Long.class));
    }
}
