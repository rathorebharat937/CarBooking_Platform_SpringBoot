package com.example.CarBookingPlatform.controller;
import com.example.CarBookingPlatform.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {
    @Autowired //👉 @Autowired means Spring will automatically create and give the required object to your class.
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/{carId}")
    public String bookCar(@PathVariable Long carId) {
        bookingService.bookCar(carId);
        return "Car Booked Successfully";
    }

    @PutMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return "Booking Cancelled";
    }
}
