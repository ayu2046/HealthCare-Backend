//package com.cts.service.impl;
//
//import com.cts.dto.DoctorDTO;
//import com.cts.entity.Doctor;
//import com.cts.entity.Users;
//import com.cts.exception.ResourceNotFoundException;
//import com.cts.repository.DoctorRepository;
//import com.cts.service.DoctorService;
//import com.cts.service.UsersService;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class DoctorServiceImpl implements DoctorService {
//
//    @Autowired
//    private DoctorRepository doctorRepository;
//
//    @Autowired
//    private UsersService usersService;
//
//    @Override
//    public Doctor saveDoctor(DoctorDTO dto) {
//        Users existingUser = usersService.getUserByEmail(dto.getEmailId());
//        if (existingUser == null) {
//            throw new IllegalArgumentException("User not found with email: " + dto.getEmailId());
//        }
//
//        if (!"DOCTOR".equalsIgnoreCase(existingUser.getUserType())) {
//            throw new IllegalArgumentException("User is not a valid doctor. Found user_type: " + existingUser.getUserType());
//        }
//
//        Doctor doctor = new Doctor();
//        doctor.setUser(existingUser);
//        doctor.setSpecialization(dto.getSpecialization());
//        doctor.setExperience(dto.getExperience());
//        doctor.setLicenseNo(dto.getLicenseNo());
//        doctor.setAvailableDays(dto.getAvailableDays());
//        doctor.setStartTime(dto.getStartTime());
//        doctor.setEndTime(dto.getEndTime());
//        doctor.setFee(dto.getFee());
//
//        return doctorRepository.save(doctor);
//    }
//
//    @Override
//    public Doctor updateDoctor(int id, Doctor updatedDoctor) {
//        Doctor existingDoctor = doctorRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + id));
//
//        existingDoctor.setSpecialization(updatedDoctor.getSpecialization());
//        existingDoctor.setFee(updatedDoctor.getFee());
//        existingDoctor.setExperience(updatedDoctor.getExperience());
//        existingDoctor.setAvailableDays(updatedDoctor.getAvailableDays());
//        existingDoctor.setLicenseNo(updatedDoctor.getLicenseNo());
//        existingDoctor.setStartTime(updatedDoctor.getStartTime());
//        existingDoctor.setEndTime(updatedDoctor.getEndTime());
//
//        return doctorRepository.save(existingDoctor);
//    }
//
//    @Override
//    public List<Doctor> getAllDoctors() {
//        return doctorRepository.findAll();
//    }
//
//    @Override
//    public Doctor getDoctorById(int id) {
//        return doctorRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + id));
//    }
//
//    @Override
//    public List<Doctor> getDoctorsBySpecialization(String specialization) {
//        List<Doctor> doctors = doctorRepository.findBySpecialization(specialization);
//        if (doctors.isEmpty()) {
//            throw new ResourceNotFoundException("No doctors found with specialization: " + specialization);
//        }
//        return doctors;
//    }
//
//    @Override
//    public List<Doctor> getDoctorsByAvailableDay(String day) {
//        List<Doctor> doctors = doctorRepository.findByAvailableDay(day);
//        if (doctors.isEmpty()) {
//            throw new ResourceNotFoundException("No doctors available on: " + day);
//        }
//        return doctors;
//    }
//
//    @Override
//    public Doctor getDoctorByLicenseNo(String licenseNo) {
//        return Optional.ofNullable(doctorRepository.findByLicenseNo(licenseNo))
//                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with License No: " + licenseNo));
//    }
//}
