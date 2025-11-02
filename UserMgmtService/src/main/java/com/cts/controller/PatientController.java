package com.cts.controller;

import com.cts.dto.PatientRequestDTO;
import com.cts.dto.PatientResponseDTO;
import com.cts.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping
    @Operation(
        summary = "Create a new Patient profile",
        description = "Creates a new patient profile and returns the saved patient details."
    )
    public ResponseEntity<PatientResponseDTO> addPatient(
            @RequestBody PatientRequestDTO patientDTO,
            @RequestHeader("Authorization") String authHeader) {
        PatientResponseDTO savedPatient = patientService.addPatient(patientDTO, authHeader);
        return ResponseEntity.ok(savedPatient);
    }

    @GetMapping
    @Operation(
        summary = "Get all Patient profiles",
        description = "Retrieves a list of all existing patient profiles."
    )
    public ResponseEntity<List<PatientResponseDTO>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Get Patient profile by ID",
        description = "Retrieves the full patient profile using the patient ID."
    )
    public ResponseEntity<PatientResponseDTO> getPatientById(@PathVariable long id) {
        PatientResponseDTO patient = patientService.getPatientById(id);
        return ResponseEntity.ok(patient);
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Update an existing Patient profile",
        description = "Updates the details of a patient profile identified by patient ID."
    )
    public ResponseEntity<PatientResponseDTO> updatePatient(
            @PathVariable long id,
            @RequestBody PatientRequestDTO patientDTO,
            @RequestHeader("Authorization") String authHeader) {
        PatientResponseDTO updatedPatient = patientService.updatePatient(patientDTO, id, authHeader);
        return ResponseEntity.ok(updatedPatient);
    }
}
