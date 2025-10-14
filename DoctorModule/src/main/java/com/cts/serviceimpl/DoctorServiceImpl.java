package com.cts.serviceimpl;


import com.cts.entity.Doctor;
import com.cts.entity.Users;
import com.cts.exceptions.ResourceNotFoundException;
import com.cts.repository.DoctorRepository;
import com.cts.repository.UsersRepository;
import com.cts.service.DoctorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional; 

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;
    
    @Autowired 
    private UsersRepository usersRepository; 

    @Override
    @Transactional 
    public Doctor saveDoctor(Doctor doctor, String emailId) {
        Optional<Users> userOptional = usersRepository.findById(emailId);

        if (userOptional.isEmpty()) {
            throw new ResourceNotFoundException("User not found with email: " + emailId);
        }

        Users user = userOptional.get();

        Optional<Doctor> existingDoctor = doctorRepository.findByUserEmailId(emailId);
        if (existingDoctor.isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Doctor profile already exists for email: " + emailId);
        }

        user.setRole("doctor");
        usersRepository.save(user);

        doctor.setUser(user);
        return doctorRepository.save(doctor);
    }

    
    @Override
    public Doctor updateDoctor(String emailId, Doctor updatedDoctor) {
        Doctor existingDoctor = doctorRepository.findByUserEmailId(emailId)
            .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with User Email: " + emailId));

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
    public Doctor getDoctorByEmailId(String emailId) {
        return doctorRepository.findByUserEmailId(emailId)
            .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with User Email: " + emailId));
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