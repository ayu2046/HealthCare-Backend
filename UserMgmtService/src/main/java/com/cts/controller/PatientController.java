package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cts.dto.PatientDTO;
import com.cts.entity.Patient;

import com.cts.service.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "PATIENT MODULE", description = "Operations related to patient")
@RequestMapping("/api/v1/patients")
public class PatientController {
//
//    @Autowired
    private PatientService pService;
    public PatientController(PatientService pService) {
        this.pService = pService;
     
    }

    @PostMapping
    @Operation(summary = "Entry of new patient", description = "Add new patient and return patient object")
    public ResponseEntity<PatientDTO> addPatient(
            @RequestBody PatientDTO patientDTO,
            @RequestHeader("Authorization") String authHeader) {

        PatientDTO savedPatient = pService.addPatient(patientDTO, authHeader);
        return ResponseEntity.ok(savedPatient);
    }


    @GetMapping
    @Operation(summary = "Get all patients", description = "Returns list of patients")
    public ResponseEntity<List<Patient>> getAll() {
        return new ResponseEntity<>(pService.getAllPatients(), HttpStatus.OK);
    }

    @GetMapping("{id}")
    @Operation(summary = "Get patient by ID", description = "Returns a patient based on the provided ID")
    public ResponseEntity<?> getPatientById(@PathVariable long id) {
        try {
            return new ResponseEntity<>(pService.getPatientById(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Patient not found", HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("{id}")
    @Operation(summary = "Update the Patient", description = "Returns the updated patient")
    public ResponseEntity<?> updatePatient(
            @RequestBody Patient patient,
            @PathVariable long id,
            @RequestHeader("Authorization") String authHeader) {

        Patient updated = pService.updatePatient(patient, id, authHeader);
        if (updated != null) {
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Patient ID is not found", HttpStatus.NOT_FOUND);
        }
    }
}


