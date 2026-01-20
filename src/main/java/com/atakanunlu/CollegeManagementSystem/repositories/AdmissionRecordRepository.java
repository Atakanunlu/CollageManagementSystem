package com.atakanunlu.CollegeManagementSystem.repositories;

import com.atakanunlu.CollegeManagementSystem.entites.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord, Long> {
}