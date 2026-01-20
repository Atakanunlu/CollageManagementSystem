package com.atakanunlu.CollegeManagementSystem.entites;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AdmissionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer fees;

    @OneToOne // owning side
    @JoinColumn(name = "student_id", nullable = false, unique = true)
    @ToString.Exclude
    private Student student;
}