package com.example.restaurant.service;

import com.example.restaurant.domain.Restaurant;
import com.example.restaurant.domain.User;
import com.example.restaurant.domain.enums.UserRole;
import com.example.restaurant.dto.AuthResponse;
import com.example.restaurant.dto.LoginRequest;
import com.example.restaurant.dto.RegisterRequest;
import com.example.restaurant.repository.RestaurantRepository;
import com.example.restaurant.repository.UserRepository;
import com.example.restaurant.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final RestaurantRepository restaurantRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepo, RestaurantRepository restaurantRepo, PasswordEncoder encoder, JwtService jwtService) {
        this.userRepo = userRepo;
        this.restaurantRepo = restaurantRepo;
        this.encoder = encoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest req) {
        Restaurant r = Restaurant.builder().name(req.restaurantName()).build();
        restaurantRepo.save(r);

        User owner = User.builder()
                .name(req.ownerName())
                .email(req.email())
                .passwordHash(encoder.encode(req.password()))
                .role(UserRole.OWNER)
                .restaurant(r)
                .build();
        userRepo.save(owner);

        String token = jwtService.generateToken(owner.getEmail(), Map.of("rid", r.getId(), "uid", owner.getId(), "role", owner.getRole().name()));
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest req) {
        User user = userRepo.findAll().stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(req.email()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(req.password(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getEmail(), Map.of("rid", user.getRestaurant().getId(), "uid", user.getId(), "role", user.getRole().name()));
        return new AuthResponse(token);
    }
}
