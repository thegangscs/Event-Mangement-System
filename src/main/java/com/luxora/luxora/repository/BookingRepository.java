package com.luxora.luxora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.luxora.luxora.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    // User ID ke basis par saari bookings find karne ke liye
    List<Booking> findByUserId(Long userId);
}