package com.cts.service;


import com.cts.entity.Doctor;
import java.util.List;

public interface DoctorService {
    Doctor saveDoctor(Doctor doctor, String emailId);
    Doctor updateDoctor(String emailId, Doctor updatedDoctor); 
    List<Doctor> getAllDoctors();
    Doctor getDoctorByEmailId(String emailId); 
    List<Doctor> getDoctorsBySpecialization(String specialization);
    List<Doctor> getDoctorsByAvailableDay(String day);
    Doctor getDoctorByLicenseNo(String licenseNo);
}