package com.example.LAB308.model.EventManagement;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false) // Ignoriert Superklasse für equals/hashCode
public class Conference extends Event {

    @OneToMany(mappedBy = "conference")
    private List<Speaker> speakers;
}
