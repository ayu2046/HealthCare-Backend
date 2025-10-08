package com.cts.service;


import com.cts.entity.Doctor;
import java.util.List;

public interface DoctorService {
    Doctor saveDoctor(Doctor doctor, String emailId);
    Doctor updateDoctor(int id, Doctor updatedDoctor);
    List<Doctor> getAllDoctors();
    Doctor getDoctorById(int id);
    List<Doctor> getDoctorsBySpecialization(String specialization);
    List<Doctor> getDoctorsByAvailableDay(String day);
    Doctor getDoctorByLicenseNo(String licenseNo);
}