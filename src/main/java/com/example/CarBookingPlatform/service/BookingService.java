package com.example.CarBookingPlatform.service;

import com.example.CarBookingPlatform.model.Booking;
import com.example.CarBookingPlatform.model.Car;
import com.example.CarBookingPlatform.repository.BookingRepository;
import com.example.CarBookingPlatform.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final CarRepository carRepository;
    private final BookingRepository bookingRepository;

    public BookingService(CarRepository carRepository, BookingRepository bookingRepository) {
        this.carRepository = carRepository;
        this.bookingRepository = bookingRepository;
    }

    // 🔹 Existing API style booking
    public void bookCar(Long carId) {
        Car car = carRepository.findById(carId).orElseThrow();

        if (!car.isAvailable()) {
            throw new RuntimeException("Car not available");
        }

        car.setAvailable(false);
        carRepository.save(car);

        Booking booking = new Booking();
        booking.setCar(car);
        booking.setStatus("BOOKED");
        bookingRepository.save(booking);
    }

    // 🔹 Website form booking
    public Booking createBooking(Booking booking) {

        Car car = carRepository.findById(booking.getCar().getId()).orElseThrow();

        if (!car.isAvailable()) {
            throw new RuntimeException("Car not available");
        }

        car.setAvailable(false);
        carRepository.save(car);

        booking.setCar(car);
        booking.setStatus("BOOKED");
        return bookingRepository.save(booking);
    }

    // 🔹 Get all bookings (for rides page)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // 🔹 Cancel booking
    public void cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow();
        Car car = booking.getCar();

        car.setAvailable(true);
        carRepository.save(car);

        bookingRepository.delete(booking);
    }
}
