package ru.kpfu.itis.Kolodeznikova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.kpfu.itis.Kolodeznikova.entity.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

}
