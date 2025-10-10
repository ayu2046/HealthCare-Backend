package com.cts.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.entity.Patient;
import com.cts.entity.Users;
import com.cts.exception.PatientNotFoundException;
import com.cts.repository.PatientRepository;
import com.cts.service.PatientService;
import com.cts.service.UsersService;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository pRepo;

    @Autowired
    private UsersService usersService;

    @Override
    public Patient addPatient(Patient patient) {
        Users user = patient.getUser();
        if (user == null || user.getEmailId() == null) {
            throw new IllegalArgumentException("User information is missing.");
        }

        Users existingUser = usersService.getUserByEmail(user.getEmailId());
        if (existingUser == null ) {
            throw new IllegalArgumentException("User is not a valid patient. Email ID not found.");
        }

        patient.setUser(existingUser);
        return pRepo.save(patient);
    }

    @Override
    public List<Patient> getAllPatients() {
        return pRepo.findAll();
    }

    @Override
    public Patient getPatientById(long id) {
        return pRepo.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient " + id + " is not found"));
    }

    @Override
    public Patient updatePatient(Patient patient, long id) {
        Patient existingPatient = pRepo.findById(id).orElse(null);
        if (existingPatient == null) return null;

        Users user = patient.getUser();
        if (user == null || user.getEmailId() == null) {
            throw new IllegalArgumentException("User information is missing.");
        }

        Users existingUser = usersService.getUserByEmail(user.getEmailId());
        if (existingUser == null ) {
            throw new IllegalArgumentException("User is not a valid patient.");
        }

        Patient conflict = pRepo.findByUser_EmailId(user.getEmailId());
        if (conflict != null && conflict.getId() != id) {
            throw new IllegalArgumentException("This user is already assigned to another patient.");
        }

        patient.setId(id);
        patient.setUser(existingUser);
        return pRepo.save(patient);
    }
}
