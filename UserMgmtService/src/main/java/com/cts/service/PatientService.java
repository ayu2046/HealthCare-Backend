package com.cts.service;

import java.util.List;

import com.cts.dto.PatientDTO;
import com.cts.entity.Patient;

public interface PatientService {
   
    List<Patient> getAllPatients();
    Patient getPatientById(long id);
    Patient updatePatient(Patient patient, long id, String authHeader);
	PatientDTO addPatient(PatientDTO dto, String authHeader);
}

