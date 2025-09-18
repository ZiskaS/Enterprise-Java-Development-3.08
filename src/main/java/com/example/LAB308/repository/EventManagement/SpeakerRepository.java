package com.example.LAB308.repository.EventManagement;

import com.example.LAB308.model.EventManagement.Speaker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpeakerRepository extends JpaRepository<Speaker, Long> {
}
