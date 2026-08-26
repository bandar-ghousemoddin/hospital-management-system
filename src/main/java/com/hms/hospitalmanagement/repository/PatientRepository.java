package com.hms.hospitalmanagement.repository;

import com.hms.hospitalmanagement.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
