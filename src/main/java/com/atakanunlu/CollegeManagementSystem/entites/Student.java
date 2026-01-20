package com.atakanunlu.CollegeManagementSystem.entites;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @ManyToMany(mappedBy = "students") // inverse side
    @ToString.Exclude
    @Builder.Default
    private List<Professor> professors = new ArrayList<>();

    @ManyToMany(mappedBy = "students") // inverse side
    @ToString.Exclude
    @Builder.Default
    private List<Subject> subjects = new ArrayList<>();

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true) // inverse side
    @ToString.Exclude
    private AdmissionRecord admissionRecord;
}