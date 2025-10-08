package com.cts.service;

import com.cts.entity.Doctor;
import java.util.List;

public interface DoctorService {
    Doctor saveDoctor(Doctor doctor);
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(int id);
    Doctor getDoctorsBySpecialization(String specialization);
    List<Doctor> getDoctorsByAvailableDay(String day);
    Doctor getDoctorByLicenseNo(String licenseNo);
	Doctor updateDoctorById(int id, Doctor updatedDoctor);
}