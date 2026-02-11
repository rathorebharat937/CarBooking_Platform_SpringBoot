package com.example.CarBookingPlatform.repository;


import com.example.CarBookingPlatform.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
