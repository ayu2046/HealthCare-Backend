package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cts.entity.Patient;
//import com.cts.entity.Users;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Use this if Patient has a direct emailId field
    boolean existsByEmailId(String emailId);

    Patient findByEmailId(String emailId);
}
