package com.example.CarBookingPlatform.model;

import jakarta.persistence.*;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;
    private double price;

    private boolean available;   // 🔥 REQUIRED

    // Getters & Setters

    public Long getId() { return id; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean isAvailable() { return available; }   // 🔥 REQUIRED
    public void setAvailable(boolean available) { this.available = available; }  // 🔥 REQUIRED
}
