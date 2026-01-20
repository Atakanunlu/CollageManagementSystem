package com.atakanunlu.CollegeManagementSystem.repositories;

import com.atakanunlu.CollegeManagementSystem.entites.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
}