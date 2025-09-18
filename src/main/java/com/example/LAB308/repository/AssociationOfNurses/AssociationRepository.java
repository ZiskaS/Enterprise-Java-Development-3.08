package com.example.LAB308.repository.AssociationOfNurses;

import com.example.LAB308.model.AssociationOfNurses.Association;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssociationRepository extends JpaRepository<Association, Long> {
}
