package com.example.LAB308.repository.EventManagement;

import com.example.LAB308.model.EventManagement.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {
}
