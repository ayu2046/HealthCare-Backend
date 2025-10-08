package com.cts.service;

import com.cts.entity.Doctor;
import java.util.List;

public interface DoctorService {
<<<<<<< HEAD
    Doctor saveDoctor(Doctor doctor);
=======
    Doctor saveDoctor(Doctor doctor, String emailId);
    Doctor updateDoctor(int id, Doctor updatedDoctor);
>>>>>>> 88000052c8b6eeb5fb28b03636594b7c1c5e2280
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(int id);
    Doctor getDoctorsBySpecialization(String specialization);
    List<Doctor> getDoctorsByAvailableDay(String day);
    Doctor getDoctorByLicenseNo(String licenseNo);
	Doctor updateDoctorById(int id, Doctor updatedDoctor);
}