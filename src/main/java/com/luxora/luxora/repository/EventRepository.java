package com.luxora.luxora.repository;

import org.springframework.data.jpa.repository.JpaRepository; // Event class ka sahi path
import org.springframework.stereotype.Repository; // Ye import zaroori hai

import com.luxora.luxora.entity.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
}