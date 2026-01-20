package com.atakanunlu.CollegeManagementSystem.repositories;

import com.atakanunlu.CollegeManagementSystem.entites.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}