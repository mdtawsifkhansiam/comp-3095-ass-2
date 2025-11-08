package com.example.wellnessservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Event {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;

    @NotBlank private String title;

    @NotBlank
    @Column(length = 2000)
    private String description;

    @NotNull private LocalDateTime date;

    @NotBlank private String location;

    @NotNull @Positive private Integer capacity;

    @ElementCollection(fetch = FetchType.EAGER)
    private Set<String> registeredStudents = new HashSet<>();

    @ElementCollection
    private Set<Long> resourceIds = new HashSet<>();

    public Long getEventId() { return eventId; }
    public void setEventId(Long eventId) { this.eventId = eventId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Set<String> getRegisteredStudents() { return registeredStudents; }
    public void setRegisteredStudents(Set<String> registeredStudents) { this.registeredStudents = registeredStudents; }
    public Set<Long> getResourceIds() { return resourceIds; }
    public void setResourceIds(Set<Long> resourceIds) { this.resourceIds = resourceIds; }
}