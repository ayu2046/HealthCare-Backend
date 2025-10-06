package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.entity.Patient;
import com.cts.repository.PatientRepository;

@Service
public class PatientService {
    @Autowired
    private PatientRepository repository;

    public Patient savePatient(Patient patient) {
        return repository.save(patient);
    }

    public Patient updatePatient(Long id, Patient updatedPatient) {
        Patient patient = repository.findById(id).orElseThrow();
        patient.setBloodType(updatedPatient.getBloodType());
        patient.setEmergencyContact(updatedPatient.getEmergencyContact());
        patient.setMedicalHistory(updatedPatient.getMedicalHistory());
        patient.setAllergies(updatedPatient.getAllergies());
        patient.setHomeAddress(updatedPatient.getHomeAddress());
        return repository.save(patient);
    }
    public List<Patient> getAllPatients() {
        return repository.findAll();
    }
}
