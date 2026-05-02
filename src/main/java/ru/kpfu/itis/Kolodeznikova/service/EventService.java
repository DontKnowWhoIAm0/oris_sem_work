package ru.kpfu.itis.Kolodeznikova.service;

import ru.kpfu.itis.Kolodeznikova.entity.Event;
import ru.kpfu.itis.Kolodeznikova.entity.enums.EventStatus;
import ru.kpfu.itis.Kolodeznikova.entity.enums.EventType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EventService {
    List<Event> findAll();
    Optional<Event> findById(Long id);
    Event create(String title, String description, EventType type, String location,
                 LocalDateTime startTime, LocalDateTime endTime, Integer capacity, Long organizerId, EventStatus status);
    Optional<Event> update(Long id, String title, String description, EventType type, String location,
                           LocalDateTime startTime, LocalDateTime endTime, Integer capacity, Long organizerId, EventStatus status);
    boolean delete(Long id);
}