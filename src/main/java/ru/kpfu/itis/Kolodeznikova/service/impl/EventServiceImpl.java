package ru.kpfu.itis.Kolodeznikova.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kpfu.itis.Kolodeznikova.entity.Event;
import ru.kpfu.itis.Kolodeznikova.entity.enums.EventStatus;
import ru.kpfu.itis.Kolodeznikova.entity.enums.EventType;
import ru.kpfu.itis.Kolodeznikova.repository.EventRepository;
import ru.kpfu.itis.Kolodeznikova.service.EventService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
//    private final UserRepository userRepository;

//    public EventServiceImpl(EventRepository eventRepository, UserRepository userRepository) {
//        this.eventRepository = eventRepository;
//        this.userRepository = userRepository;
//    }

    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }

    @Override
    @Transactional
    public Event create(String title, String description, EventType type, String location,
                        LocalDateTime startTime, LocalDateTime endTime, Integer capacity, Long organizerId, EventStatus status) {

//        User organizer = userRepository.findById(organizerId)
//                .orElseThrow(() -> new RuntimeException("Organizer not found"));

        Event event = new Event();
        event.setTitle(title);
        event.setDescription(description);
        event.setType(type);
        event.setLocation(location);
        event.setStartTime(startTime);
        event.setEndTime(endTime);
        event.setCapacity(capacity);
//        event.setOrganizer(organizer);
        event.setStatus(status);
        event.setCreatedAt(LocalDateTime.now());
        event.setUpdatedAt(LocalDateTime.now());

        return eventRepository.save(event);
    }

    @Override
    @Transactional
    public Optional<Event> update(Long id, String title, String description, EventType type, String location,
                                  LocalDateTime startTime, LocalDateTime endTime, Integer capacity, Long organizerId, EventStatus status) {
        return eventRepository.findById(id).map(event -> {
            event.setTitle(title);
            event.setDescription(description);
            event.setType(type);
            event.setLocation(location);
            event.setStartTime(startTime);
            event.setEndTime(endTime);
            event.setCapacity(capacity);
            event.setStatus(status);
            event.setUpdatedAt(LocalDateTime.now());
            return event;
        });
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        if (!eventRepository.existsById(id)) {
            return false;
        }
        eventRepository.deleteById(id);
        return true;
    }
}
