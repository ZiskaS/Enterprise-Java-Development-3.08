package com.example.LAB308.repository.EventManagement;

import com.example.LAB308.model.EventManagement.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
}
