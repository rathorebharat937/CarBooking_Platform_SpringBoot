package com.example.CarBookingPlatform.repository;

import com.example.CarBookingPlatform.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//This is part of Spring Data JPA, used in Spring Boot apps
// to talk to the database without writing SQL manually.


public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByAvailableTrue();
}



