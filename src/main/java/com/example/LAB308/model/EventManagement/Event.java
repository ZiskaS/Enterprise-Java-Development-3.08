package com.example.LAB308.model.EventManagement;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
@NoArgsConstructor
public abstract class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private Integer duration; // in hours
    private String location;
    private String title;

    @OneToMany(mappedBy = "event")
    private List<Guest> guests;

    public Event(Long id, LocalDate date, Integer duration, String location, String title) {
        this.id = id;
        this.date = date;
        this.duration = duration;
        this.location = location;
        this.title = title;
    }
}
