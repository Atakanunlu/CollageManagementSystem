package com.atakanunlu.CollegeManagementSystem;

import com.atakanunlu.CollegeManagementSystem.entites.Subject;
import com.atakanunlu.CollegeManagementSystem.service.SubjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SubjectTest {

    @Autowired
    private SubjectService subjectService;

    @Test
    public void testAssignSubjectToStudent() {
        Subject subject = Subject.builder()
                .title("Java Programming")
                .build();

        var updatedSubject = subjectService.assignSubjectToStudent(subject, 1L);

        System.out.println(updatedSubject);
    }


    @Test
    public void testCreateNewSubject(){

        Subject subject = Subject.builder()
                .title("Spring boot programing")
                .build();

        var updatedSubject = subjectService.createNewSubject(subject,1L,1L);

        System.out.println(updatedSubject);
    }

}