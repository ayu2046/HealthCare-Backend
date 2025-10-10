package com.cts.service;

import java.util.List;
import com.cts.entity.Patient;

public interface PatientService {
    Patient addPatient(Patient patient);
    List<Patient> getAllPatients();
    Patient getPatientById(long id);
    Patient updatePatient(Patient patient, long id);
}

