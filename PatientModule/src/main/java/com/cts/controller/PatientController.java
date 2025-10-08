package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Patient;
import com.cts.service.PatientService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "PATIENT MODULE", description = "Operations related to patient")
@RequestMapping("/patients")
public class PatientController {
    @Autowired
    private PatientService pService;

    @PostMapping
    @Operation( summary = "Entry of new patient", description = "Add new patient and return patient object" )
    public ResponseEntity<Patient> addPlayer(@RequestBody  Patient patient) {
		patient = pService.addPatient(patient);
		return new ResponseEntity<Patient>(patient, HttpStatus.CREATED);
    }
    
    @GetMapping
    @Operation( summary = "Get all patients", description = "Returns list of patients" )
	public ResponseEntity<List<Patient>> getAll() {
		List<Patient> list = pService.getAllPatients();
		return new ResponseEntity<List<Patient>>(list, HttpStatus.OK);
	}
    
    @GetMapping("{id}")
    @Operation( summary = "Get patient by ID", description = "Returns a patient based on the provided ID" )
	public ResponseEntity<?> getPatientById(@PathVariable long id){
		Patient patient = pService.getPatientById(id);
		return new ResponseEntity<Patient>(patient, HttpStatus.OK);
	}
    
    @PutMapping("{id}")
    @Operation( summary = "Update the Patient", description = "Returns the updated patient" )
	public ResponseEntity<?> updatePatient(@RequestBody Patient patient, @PathVariable long id) {
		patient = pService.updatePatient(patient,id);
		if(patient!=null)
			return new ResponseEntity<Patient>(patient, HttpStatus.OK);
		else
			return new ResponseEntity<String>("Patient Id is not found", HttpStatus.NOT_FOUND);
	}
}

