package com.cts.serviceimpl;


import com.cts.entity.Doctor;
import com.cts.entity.Users;
import com.cts.exceptions.ResourceNotFoundException;
import com.cts.repository.DoctorRepository;
import com.cts.service.DoctorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;
//    @Autowired
//    private UserRe doctorRepository;

    @Override
    public Doctor saveDoctor(Doctor doctor, String emailId) {
    	Users user = new Users();
    	user.setEmailId(emailId);
    	doctor.setUser(user);
    	
        return doctorRepository.save(doctor);
    }
    
    @Override
    public Doctor updateDoctor(int id, Doctor updatedDoctor) {
        Doctor existingDoctor = doctorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + id));
        existingDoctor.setSpecialization(updatedDoctor.getSpecialization());
        existingDoctor.setFee(updatedDoctor.getFee());
        existingDoctor.setExperience(updatedDoctor.getExperience());
        existingDoctor.setAvailableDays(updatedDoctor.getAvailableDays());
        existingDoctor.setLicenseNo(updatedDoctor.getLicenseNo());
        existingDoctor.setStartTime(updatedDoctor.getStartTime());
        existingDoctor.setEndTime(updatedDoctor.getEndTime());
        return doctorRepository.save(existingDoctor);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor getDoctorById(int id) {
        return doctorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + id));
    }

    @Override
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
    	List<Doctor> doctors = doctorRepository.findBySpecialization(specialization);
        if (doctors.isEmpty()) {
            throw new ResourceNotFoundException("No doctors found with specialization: " + specialization);
        }
        return doctors;
    }

    @Override
    public List<Doctor> getDoctorsByAvailableDay(String day) {
    	List<Doctor> doctors = doctorRepository.findByAvailableDay(day);
        if (doctors.isEmpty()) {
            throw new ResourceNotFoundException("No doctors available on:. " + day);
        }
        return doctors;
    }

    @Override
    public Doctor getDoctorByLicenseNo(String licenseNo) {
        Doctor doctor= doctorRepository.findByLicenseNo(licenseNo);
        if(doctor==null)
        		throw new ResourceNotFoundException("Doctor not found with License No: " + licenseNo);
        return doctor;
    }
}
