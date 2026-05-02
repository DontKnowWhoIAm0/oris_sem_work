package ru.kpfu.itis.Kolodeznikova.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.kpfu.itis.Kolodeznikova.api.generated.api.EventApi;
import ru.kpfu.itis.Kolodeznikova.api.generated.dto.CreateEventRequest;
import ru.kpfu.itis.Kolodeznikova.api.generated.dto.Event;
import ru.kpfu.itis.Kolodeznikova.api.generated.dto.UpdateEventRequest;
import ru.kpfu.itis.Kolodeznikova.entity.enums.EventStatus;
import ru.kpfu.itis.Kolodeznikova.entity.enums.EventType;
import ru.kpfu.itis.Kolodeznikova.service.EventService;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
public class EventController implements EventApi {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @Override
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event> events = eventService.findAll().stream()
                .map(EventController::toDto)
                .toList();
        return ResponseEntity.ok(events);
    }

    @Override
    public ResponseEntity<Event> getEventById(Long id) {
        return eventService.findById(id)
                .map(EventController::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Event> createEvent(CreateEventRequest request) {
        ru.kpfu.itis.Kolodeznikova.entity.Event created = eventService.create(
                request.getTitle(),
                request.getDescription(),
                EventType.valueOf(request.getType().name()),
                request.getLocation(),
                request.getStartTime().toLocalDateTime(),
                request.getEndTime().toLocalDateTime(),
                request.getCapacity(),
                1234L, // request.getOrganizerId()
                EventStatus.valueOf(request.getStatus().name())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(created));
    }

    @Override
    public ResponseEntity<Event> updateEvent(Long id, UpdateEventRequest request) {
        return eventService.update(
                        id,
                        request.getTitle(),
                        request.getDescription(),
                        EventType.valueOf(request.getType().name()),
                        request.getLocation(),
                        request.getStartTime().toLocalDateTime(),
                        request.getEndTime().toLocalDateTime(),
                        request.getCapacity(),
                        1234L, // request.getOrganizerId()
                        EventStatus.valueOf(request.getStatus().name())
                )
                .map(EventController::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Void> deleteEvent(Long id) {
        return eventService.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    private static Event toDto(ru.kpfu.itis.Kolodeznikova.entity.Event entity) {
        Event event = new Event();
        event.setId(entity.getId());
        event.setTitle(entity.getTitle());
        event.setDescription(entity.getDescription());
        event.setType(Event.TypeEnum.fromValue(entity.getType().name()));
        event.setLocation(entity.getLocation());
        event.setStartTime(entity.getStartTime().atOffset(OffsetDateTime.now().getOffset()));
        event.setEndTime(entity.getEndTime().atOffset(OffsetDateTime.now().getOffset()));
        event.setCapacity(entity.getCapacity());
        event.setStatus(Event.StatusEnum.fromValue(entity.getStatus().name()));
        event.setCreatedAt(entity.getCreatedAt().atOffset(OffsetDateTime.now().getOffset()));
        event.setUpdatedAt(entity.getUpdatedAt().atOffset(OffsetDateTime.now().getOffset()));
        return  event;
    }
}
