package com.example.LAB308.repository.EventManagement;

import com.example.LAB308.model.EventManagement.Exposition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpositionRepository extends JpaRepository<Exposition, Long> {
}
