package com.cts.service;

import com.cts.entity.Doctor;
import java.util.List;

public interface DoctorService {
    Doctor saveDoctor(Doctor doctor);
//    Doctor saveDoctor(Doctor doctor, String emailId);
//    Doctor updateDoctor(int id, Doctor updatedDoctor);
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(int id);
    Doctor getDoctorsBySpecialization(String specialization);
    Doctor getDoctorsByAvailableDay(String day);
    Doctor getDoctorByLicenseNo(String licenseNo);
	Doctor updateDoctorById(int id, Doctor updatedDoctor);
//	Doctor saveDoctor(Doctor doctor);
}