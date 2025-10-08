package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.entity.Patient;
import com.cts.exception.PatientNotFoundException;
import com.cts.repository.PatientRepository;

@Service
public class PatientService {
    @Autowired
    private PatientRepository pRepo;;

    public Patient addPatient(Patient patient) {
        return pRepo.save(patient);
    }

    public List<Patient> getAllPatients() {
        return pRepo.findAll();
    }
    
    public Patient getPatientById(long id) {
		Patient patient = pRepo.findById(id).orElse(null);
		if(patient==null)
			  throw new PatientNotFoundException ("Patient "+id+" is not found");
		return patient;
	}
    
    public Patient updatePatient(Patient patient, long id) {
		Patient existingPatient = pRepo.findById(id).orElse(null);
		if(existingPatient==null)
		   return null;  // id not present
		patient.setId(id);
		return pRepo.save(patient); // update existing record
	}
}










