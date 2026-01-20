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
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @OneToMany(mappedBy = "professor",cascade = CascadeType.ALL,fetch = FetchType.EAGER) // inverse side
    @ToString.Exclude
    @Builder.Default
    private List<Subject> subjects = new ArrayList<>();

    @ManyToMany // owning side
    @ToString.Exclude
    @Builder.Default
    @JoinTable(
            name = "professor_student",
            joinColumns = @JoinColumn(name = "professor_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    private List<Student> students = new ArrayList<>();
}