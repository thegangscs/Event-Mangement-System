package com.luxora.luxora.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.luxora.luxora.entity.Booking;
import com.luxora.luxora.repository.BookingRepository;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:3000") // Frontend connectivity ke liye
public class BookingController {

    @Autowired
    private BookingRepository bookingRepo;

    // Event Book karne ke liye
    @PostMapping("/book")
    public Booking bookEvent(@RequestBody Booking booking) {
        booking.setStatus("BOOKED");
        return bookingRepo.save(booking);
    }

    // User ki Booking History dekhne ke liye
    @GetMapping("/user/{userId}")
    public List<Booking> getUserBookings(@PathVariable Long userId) {
        return bookingRepo.findByUserId(userId);
    }

    // Booking Cancel karne ke liye
    @PutMapping("/cancel/{id}")
    public Booking cancelBooking(@PathVariable Long id) {
        return bookingRepo.findById(id).map(b -> {
            b.setStatus("CANCELLED");
            return bookingRepo.save(b);
        }).orElse(null);
    }
}