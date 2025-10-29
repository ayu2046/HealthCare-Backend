package com.cts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cts.entity.Patient;
//import com.cts.entity.Users;

public interface PatientRepository extends JpaRepository<Patient, Long> {

	boolean existsByUser_EmailId(String emailId);

	Patient findByUser_EmailId(String emailId);

//	Patient findByUser(Users patientUser);
}
