package com.example.wellness.controller;

import com.example.wellness.dto.EventRequest;
import com.example.wellness.dto.EventResponse;
import com.example.wellness.dto.ResourceDTO;
import com.example.wellness.service.*;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService svc;

    public EventController(EventService svc, EventService eventService){ this.svc = svc;
    }

    @PostMapping public EventResponse create(@RequestBody @Valid EventRequest req){ return svc.create(req); }
    @GetMapping("/{id}") public EventResponse get(@PathVariable Long id){ return svc.get(id); }
    @GetMapping public List<EventResponse> list(){ return svc.list(); }
    @PutMapping("/{id}") public EventResponse update(@PathVariable Long id, @RequestBody @Valid EventRequest req){ return svc.update(id, req); }
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){ svc.delete(id); }

    @GetMapping("/search/location")
    public List<EventResponse> byLocation(@RequestParam String loc){ return svc.byLocation(loc); }

    @GetMapping("/dto")
    public List<ResourceDTO> getResourcesForTopic(@RequestParam String topic) {
        return svc.fetchResourcesForEvent(topic);
    }

        @GetMapping("/search/dates")
    public List<EventResponse> byDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end){
        return svc.byDateRange(start, end);
    }

    @PostMapping("/{id}/register") public EventResponse register(@PathVariable Long id, @RequestParam String student){ return svc.register(id, student); }
    @PostMapping("/{id}/unregister") public EventResponse unregister(@PathVariable Long id, @RequestParam String student){ return svc.unregister(id, student); }

    @PostMapping("/{id}/resources/{resourceId}") public EventResponse addResource(@PathVariable Long id, @PathVariable Long resourceId){ return svc.addResource(id, resourceId); }
    @DeleteMapping("/{id}/resources/{resourceId}") public EventResponse removeResource(@PathVariable Long id, @PathVariable Long resourceId){ return svc.removeResource(id, resourceId); }
}