package com.cts.controller;

import com.cts.entity.Doctor;

import com.cts.service.DoctorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@Tag(name = "Doctor Management", description = "Operations related to doctor profiles and availability")
public class DoctorController {

    private DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
		super();
		this.doctorService = doctorService;
	}

    @PostMapping("/{emailId}")
    @Operation(summary = "Create a new Doctor profile", description = "Creates a new doctor profile, validates if the user exists by email, and sets the user role to 'doctor'.")
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor, @PathVariable String emailId) {
        Doctor savedDoctor = doctorService.saveDoctor(doctor, emailId);
        return ResponseEntity.ok(savedDoctor);
    }

    @GetMapping
    @Operation(summary = "Get all Doctor profiles", description = "Retrieves a list of all existing doctor profiles.")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @PutMapping("/{emailId}")
    @Operation(summary = "Update an existing Doctor profile", description = "Updates the professional details of a doctor profile identified by user email.")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable String emailId, @RequestBody Doctor doctor) {
        Doctor updatedDoctor = doctorService.updateDoctor(emailId, doctor);
        return ResponseEntity.ok(updatedDoctor);
    }

    @GetMapping("/{emailId}")
    @Operation(summary = "Get Doctor profile by Email ID", description = "Retrieves the full doctor profile using the associated user's email ID.")
    public ResponseEntity<Doctor> getDoctorByEmailId(@PathVariable String emailId) {
        Doctor doctor = doctorService.getDoctorByEmailId(emailId);
        return ResponseEntity.ok(doctor);
    }

    @GetMapping("/specialization/{specialization}")
    @Operation(summary = "Get Doctors by Specialization", description = "Retrieves a list of doctors based on their specialization.")
    public ResponseEntity<List<Doctor>> getDoctorsBySpecialization(@PathVariable String specialization) {
        return ResponseEntity.ok(doctorService.getDoctorsBySpecialization(specialization));
    }

    @GetMapping("/available/{day}")
    @Operation(summary = "Get Doctors by Available Day", description = "Retrieves a list of doctors available on a specific day.")
    public ResponseEntity<List<Doctor>> getDoctorsByAvailableDay(@PathVariable String day) {
        return ResponseEntity.ok(doctorService.getDoctorsByAvailableDay(day));
    }

    @GetMapping("/license/{licenseNo}")
    @Operation(summary = "Get Doctor by License Number", description = "Retrieves a single doctor profile using their unique license number.")
    public ResponseEntity<Doctor> getDoctorByLicenseNo(@PathVariable String licenseNo) {
        return ResponseEntity.ok(doctorService.getDoctorByLicenseNo(licenseNo));
    }


    
}