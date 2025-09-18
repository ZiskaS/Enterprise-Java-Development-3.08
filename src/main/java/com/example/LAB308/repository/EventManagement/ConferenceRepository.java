package com.example.LAB308.repository.EventManagement;

import com.example.LAB308.model.EventManagement.Conference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConferenceRepository extends JpaRepository<Conference, Long> {
}
