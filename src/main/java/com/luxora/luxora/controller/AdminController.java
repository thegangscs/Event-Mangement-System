package com.luxora.luxora.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping; // Ye line check karein
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.luxora.luxora.entity.Booking;
import com.luxora.luxora.repository.BookingRepository;
import com.luxora.luxora.repository.EventRepository;
import com.luxora.luxora.repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminController {

    @Autowired
    private BookingRepository bookingRepo;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private EventRepository eventRepo;

    // 1. Stats for Analytics Dashboard
    @GetMapping("/stats")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userRepo.count());
        stats.put("totalEvents", eventRepo.count());
        stats.put("totalBookings", bookingRepo.count());
        // Revenue calculation logic
        double revenue = bookingRepo.findAll().stream()
                .filter(b -> "APPROVED".equals(b.getStatus()))
                .mapToDouble(b -> b.getEvent().getPrice())
                .sum();
        stats.put("totalRevenue", revenue);
        return stats;
    }

    // 2. Approve/Reject Booking
    @PutMapping("/bookings/{id}/status")
    public Booking updateBookingStatus(@PathVariable Long id, @RequestParam String status) {
        return bookingRepo.findById(id).map(b -> {
            b.setStatus(status);
            return bookingRepo.save(b);
        }).orElse(null);
    }
}