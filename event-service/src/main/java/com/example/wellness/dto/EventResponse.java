package com.example.wellness.dto;

import java.time.LocalDateTime;
import java.util.Set;

public record EventResponse(
        Long eventId,
        String title,
        String description,
        LocalDateTime date,
        String location,
        Integer capacity,
        int registeredCount,
        Set<Long> resourceIds
) {}