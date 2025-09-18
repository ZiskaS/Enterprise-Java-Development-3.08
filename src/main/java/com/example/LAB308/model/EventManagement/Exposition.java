package com.example.LAB308.model.EventManagement;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
public class Exposition extends Event {

    public Exposition() {
        super();
    }

    public Exposition(Long id, java.time.LocalDate date, Integer duration, String location, String title) {
        super(id, date, duration, location, title);
    }
}
