package com.cts.serviceimpl;

import com.cts.entity.Doctor;
<<<<<<< HEAD
=======
import com.cts.entity.Users;
import com.cts.exceptions.ResourceNotFoundException;
>>>>>>> 88000052c8b6eeb5fb28b03636594b7c1c5e2280
import com.cts.repository.DoctorRepository;
import com.cts.repository.UsersRepository;
import com.cts.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorServiceImpl implements DoctorService {

	@Autowired
	private DoctorRepository doctorRepository;

<<<<<<< HEAD
	@Autowired
	private UsersRepository usersRepository;
=======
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
>>>>>>> 88000052c8b6eeb5fb28b03636594b7c1c5e2280

	@Override
	public Doctor saveDoctor(Doctor doctor) {
		if (doctor.getUser() != null) {
			if (!usersRepository.existsById(doctor.getUser().getEmail())) {
				usersRepository.save(doctor.getUser());
			}
		} else {
			throw new RuntimeException("User information is required for Doctor");
		}
		return doctorRepository.save(doctor);
	}

<<<<<<< HEAD
	@Override
	public List<Doctor> getAllDoctors() {
		return doctorRepository.findAll();
	}

	@Override
	public Doctor getDoctorById(int id) {
		return doctorRepository.findById(id).orElse(null);
	}

	@Override
	public Doctor getDoctorsBySpecialization(String specialization) {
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

	@Override
	public Doctor updateDoctorById(int id, Doctor updatedDoctor) {
        Optional<Doctor> optionalDoctor = doctorRepository.findById(id);

        if (optionalDoctor.isPresent()) {
            Doctor existingDoctor = optionalDoctor.get();

            // Update all relevant fields
            existingDoctor.setFee(updatedDoctor.getFee());
            existingDoctor.setSpecialization(updatedDoctor.getSpecialization());
            existingDoctor.setExperience(updatedDoctor.getExperience());
            existingDoctor.setLicenseNo(updatedDoctor.getLicenseNo());
            existingDoctor.setAvailableDays(updatedDoctor.getAvailableDays());
            existingDoctor.setStartTime(updatedDoctor.getStartTime());
            existingDoctor.setEndTime(updatedDoctor.getEndTime());

            return doctorRepository.save(existingDoctor);
        } else {
            throw new RuntimeException("Doctor with ID " + id + " not found");
        }
=======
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
>>>>>>> 88000052c8b6eeb5fb28b03636594b7c1c5e2280
    }
}