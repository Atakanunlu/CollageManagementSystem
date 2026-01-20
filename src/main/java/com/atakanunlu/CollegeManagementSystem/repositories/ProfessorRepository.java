package com.atakanunlu.CollegeManagementSystem.repositories;

import com.atakanunlu.CollegeManagementSystem.entites.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    @Query("select p from Professor p LEFT JOIN Fetch p.subjects")
    List<Professor> getAllProfessorWithSubjects();

}