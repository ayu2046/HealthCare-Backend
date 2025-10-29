package com.cts.controller;

import com.cts.dto.DoctorDTO;
import com.cts.entity.Doctor;
import com.cts.service.DoctorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "DOCTOR MODULE", description = "Operations related to doctor")
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/register")
    @Operation(summary = "Register a new doctor", description = "Add doctor details for a user with DOCTOR role")
    public ResponseEntity<?> registerDoctor(@RequestBody DoctorDTO dto) {
        try {
            Doctor savedDoctor = doctorService.saveDoctor(dto);
            return ResponseEntity.ok(savedDoctor);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Get all doctors
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    // Update doctor by ID
    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable int id, @RequestBody Doctor doctor) {
        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return ResponseEntity.ok(updatedDoctor);
    }

    // Get doctor by ID
    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctorById(@PathVariable int id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    // Get doctors by specialization
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<Doctor>> getDoctorsBySpecialization(@PathVariable String specialization) {
        return ResponseEntity.ok(doctorService.getDoctorsBySpecialization(specialization));
    }

    // Get doctors by available day
    @GetMapping("/available-day/{day}")
    public ResponseEntity<List<Doctor>> getDoctorsByAvailableDay(@PathVariable String day) {
        return ResponseEntity.ok(doctorService.getDoctorsByAvailableDay(day));
    }

    // Get doctor by license number
    @GetMapping("/license/{licenseNo}")
    public ResponseEntity<Doctor> getDoctorByLicenseNo(@PathVariable String licenseNo) {
        return ResponseEntity.ok(doctorService.getDoctorByLicenseNo(licenseNo));
    }
}
