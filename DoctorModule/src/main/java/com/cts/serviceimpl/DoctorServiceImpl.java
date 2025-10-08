package com.cts.serviceimpl;

import com.cts.entity.Doctor;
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

	@Autowired
	private UsersRepository usersRepository;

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
    }
}