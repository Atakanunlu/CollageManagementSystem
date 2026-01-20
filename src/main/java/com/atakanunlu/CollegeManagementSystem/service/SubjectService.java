package com.atakanunlu.CollegeManagementSystem.service;

import com.atakanunlu.CollegeManagementSystem.entites.Professor;
import com.atakanunlu.CollegeManagementSystem.entites.Student;
import com.atakanunlu.CollegeManagementSystem.entites.Subject;
import com.atakanunlu.CollegeManagementSystem.repositories.ProfessorRepository;
import com.atakanunlu.CollegeManagementSystem.repositories.StudentRepository;
import com.atakanunlu.CollegeManagementSystem.repositories.SubjectRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;
    private final ProfessorRepository professorRepository;

    @Transactional
    public Subject assignSubjectToStudent(Subject subject, Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        // İlişkiyi kur
        subject.getStudents().add(student);
        student.getSubjects().add(subject);

        // Kaydet ve döndür
        return subjectRepository.save(subject);
    }

    @Transactional
    public Subject createNewSubject(Subject subject, Long professorId,Long studentId){

        Professor professor = professorRepository.findById(professorId).orElseThrow();
        Student student = studentRepository.findById(studentId).orElseThrow();

        subject.setProfessor(professor);
        subject.getStudents().add(student);

        subjectRepository.save(subject);

        return subject;


    }

}