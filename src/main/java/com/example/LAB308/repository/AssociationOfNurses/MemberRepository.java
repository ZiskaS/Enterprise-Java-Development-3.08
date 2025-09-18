package com.example.LAB308.repository.AssociationOfNurses;

import com.example.LAB308.model.AssociationOfNurses.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
}
