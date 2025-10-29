package com.cts.controller;

import com.cts.client.AuthClient;
import com.cts.dto.DoctorRequestDTO;
import com.cts.dto.DoctorResponseDTO;
import com.cts.service.DoctorService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
@Tag(name = "Doctor Management", description = "Operations related to doctor profiles and availability")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
     
    }

    @PostMapping
    @Operation(summary = "Create a new Doctor profile", description = "Creates a new doctor profile, validates if the user exists by email, and sets the user role to 'doctor'.")
    public ResponseEntity<DoctorResponseDTO> createDoctor(@RequestBody DoctorRequestDTO doctorDTO, @RequestHeader("Authorization") String authHeader) {
        DoctorResponseDTO savedDoctor = doctorService.saveDoctor(doctorDTO, authHeader);
        return ResponseEntity.ok(savedDoctor);
    }

    @GetMapping
    @Operation(summary = "Get all Doctor profiles", description = "Retrieves a list of all existing doctor profiles.")
    public ResponseEntity<List<DoctorResponseDTO>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @PutMapping("/{doctorId}")
    @Operation(summary = "Update an existing Doctor profile", description = "Updates the professional details of a doctor profile identified by doctor ID.")
    public ResponseEntity<DoctorResponseDTO> updateDoctor(@PathVariable String doctorId, @RequestBody DoctorRequestDTO doctorDTO, @RequestHeader("Authorization") String authHeader) {
        DoctorResponseDTO updatedDoctor = doctorService.updateDoctor(doctorId, doctorDTO, authHeader);
        return ResponseEntity.ok(updatedDoctor);
    }

    @GetMapping("/{doctorId}")
    @Operation(summary = "Get Doctor profile by ID", description = "Retrieves the full doctor profile using the doctor ID.")
    public ResponseEntity<DoctorResponseDTO> getDoctorById(@PathVariable String doctorId) {
        DoctorResponseDTO doctor = doctorService.getDoctorByEmailId(doctorId);
        return ResponseEntity.ok(doctor);
    }

    @GetMapping("/specialization/{specialization}")
    @Operation(summary = "Get Doctors by Specialization", description = "Retrieves a list of doctors based on their specialization.")
    public ResponseEntity<List<DoctorResponseDTO>> getDoctorsBySpecialization(@PathVariable String specialization) {
        return ResponseEntity.ok(doctorService.getDoctorsBySpecialization(specialization));
    }

    @GetMapping("/available/{day}")
    @Operation(summary = "Get Doctors by Available Day", description = "Retrieves a list of doctors available on a specific day.")
    public ResponseEntity<List<DoctorResponseDTO>> getDoctorsByAvailableDay(@PathVariable String day) {
        return ResponseEntity.ok(doctorService.getDoctorsByAvailableDay(day));
    }

    @GetMapping("/license/{licenseNo}")
    @Operation(summary = "Get Doctor by License Number", description = "Retrieves a single doctor profile using their unique license number.")
    public ResponseEntity<DoctorResponseDTO> getDoctorByLicenseNo(@PathVariable String licenseNo) {
        return ResponseEntity.ok(doctorService.getDoctorByLicenseNo(licenseNo));
    }
}