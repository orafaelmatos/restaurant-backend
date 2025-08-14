package com.example.restaurant.domain;

import jakarta.persistence.*;

import java.time.Instant;

@Entity @Table(name = "restaurants")
public class Restaurant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String cnpj;
    private String address;
    private String phone;
    private Instant createdAt = Instant.now();

    // Default constructor
    public Restaurant() {}

    // All-args constructor
    public Restaurant(Long id, String name, String cnpj, String address, String phone, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.cnpj = cnpj;
        this.address = address;
        this.phone = phone;
        this.createdAt = createdAt;
    }

    // Builder pattern
    public static RestaurantBuilder builder() {
        return new RestaurantBuilder();
    }

    public static class RestaurantBuilder {
        private Long id;
        private String name;
        private String cnpj;
        private String address;
        private String phone;
        private Instant createdAt = Instant.now();

        public RestaurantBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public RestaurantBuilder name(String name) {
            this.name = name;
            return this;
        }

        public RestaurantBuilder cnpj(String cnpj) {
            this.cnpj = cnpj;
            return this;
        }

        public RestaurantBuilder address(String address) {
            this.address = address;
            return this;
        }

        public RestaurantBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public RestaurantBuilder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Restaurant build() {
            return new Restaurant(id, name, cnpj, address, phone, createdAt);
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
