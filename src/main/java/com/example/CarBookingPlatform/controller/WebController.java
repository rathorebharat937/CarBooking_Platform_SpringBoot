package com.example.CarBookingPlatform.controller;

import com.example.CarBookingPlatform.model.Booking;
import com.example.CarBookingPlatform.model.Car;
import com.example.CarBookingPlatform.repository.CarRepository;
import com.example.CarBookingPlatform.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final CarRepository carRepository;
    private final BookingService bookingService;

    public WebController(CarRepository carRepository, BookingService bookingService) {
        this.carRepository = carRepository;
        this.bookingService = bookingService;
    }

    // ✅ HOME PAGE
    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("cars", carRepository.findAll());

        Booking booking = new Booking();
        booking.setCar(new Car());   // IMPORTANT for form binding

        model.addAttribute("booking", booking);
        return "index";
    }

    // ✅ BOOK RIDE
    @PostMapping("/book")
    public String book(@ModelAttribute Booking booking) {
        bookingService.createBooking(booking);
        return "redirect:/bookings";
    }

    // ✅ VIEW RIDES
    @GetMapping("/bookings")
    public String bookings(Model model) {
        model.addAttribute("rides", bookingService.getAllBookings());
        return "bookings";
    }

    // ✅ CANCEL RIDE
    @GetMapping("/cancel/{id}")
    public String cancel(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return "redirect:/bookings";
    }

    // ✅ ADD CAR PAGE
    @GetMapping("/addCar")
    public String addCarPage(Model model) {
        model.addAttribute("car", new Car());
        return "addCar";
    }

    // ✅ SAVE CAR
    @PostMapping("/saveCar")
    public String saveCar(Car car) {
        car.setAvailable(true);
        carRepository.save(car);
        return "redirect:/";
    }
}
