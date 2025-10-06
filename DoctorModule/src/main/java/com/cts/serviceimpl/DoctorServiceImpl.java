package com.cts.serviceimpl;


import com.cts.entity.Doctor;
import com.cts.entity.Users;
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
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    @Override
    public Doctor getDoctorById(int id) {
        return doctorRepository.findById(id).orElse(null);
    }

    @Override
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }

    @Override
    public List<Doctor> getDoctorsByAvailableDay(String day) {
        return doctorRepository.findByAvailableDay(day);
    }

    @Override
    public Doctor getDoctorByLicenseNo(String licenseNo) {
        return doctorRepository.findByLicenseNo(licenseNo);
    }
}
