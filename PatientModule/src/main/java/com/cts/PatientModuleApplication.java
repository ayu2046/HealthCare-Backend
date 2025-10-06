package com.cts;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Patient;
import com.cts.service.PatientService;

@SpringBootApplication
@RestController
public class PatientModuleApplication {

    @Autowired
    private PatientService patientService;

    public static void main(String[] args) {
        SpringApplication.run(PatientModuleApplication.class, args);
    }

    // Test to insert a patient
    @GetMapping("/test-insert")
    public String testInsert() {
        Patient patient = new Patient();
        patient.setBloodType("A+");
        patient.setEmergencyContact("9876543210");
        patient.setMedicalHistory("Diabetes");
        patient.setAllergies("None");
        patient.setHomeAddress("123 Main Street, Coimbatore");

        patientService.savePatient(patient);

        return "Patient inserted successfully!";
    }
    @GetMapping("/patients")
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }
    
}