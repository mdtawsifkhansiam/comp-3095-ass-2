package com.example.wellnessservice.repository;

import com.example.wellnessservice.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByLocationIgnoreCase(String location);
    List<Event> findByDateBetween(LocalDateTime start, LocalDateTime end);
}