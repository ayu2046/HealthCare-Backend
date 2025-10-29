package com.cts.repository;


import com.cts.entity.Doctor;
import com.cts.entity.Users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

    @Query("SELECT d FROM Doctor d WHERE d.specialization = ?1")
    List<Doctor> findBySpecialization(String specialization);

    @Query("SELECT d FROM Doctor d WHERE d.availableDays LIKE %?1%")
    List<Doctor> findByAvailableDay(String day);

    @Query("SELECT d FROM Doctor d WHERE d.licenseNo = ?1")
    Doctor findByLicenseNo(String licenseNo);

	Doctor findByUser(Users doctorUser);

	
}