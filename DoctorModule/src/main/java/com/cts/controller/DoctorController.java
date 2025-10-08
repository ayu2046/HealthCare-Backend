package com.cts.controller;

import com.cts.entity.Doctor;
import com.cts.service.DoctorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@Tag(name = "Doctor Controller", description = "Operations related to Doctor")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    
//    public Doctor createDoctor(@RequestBody Doctor doctor) {
//        return doctorService.saveDoctor(doctor);
//    }
    @PostMapping
    @Operation( summary = "Entry for new Doctor", description = "Add a new doctor and Returns Doctor object" )
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor) {
		Doctor createDoctor = doctorService.saveDoctor(doctor);
		return new ResponseEntity<>(createDoctor, HttpStatus.CREATED);
	}

    
//    public List<Doctor> getAllDoctors() {
//        return doctorService.getAllDoctors();
//    }
    @GetMapping
    @Operation( summary = "Get all Doctors", description = "Returns  doctor list" )
    public ResponseEntity<?> getAllDoctors() {
		List<Doctor> doctors = doctorService.getAllDoctors();
		if (doctors.isEmpty()) {
			return new ResponseEntity<>("There is no player", HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(doctors, HttpStatus.OK);
	}
    
    @PutMapping("/{id}")
    @Operation(
        summary = "Update doctor by ID",
        description = "Updates the details of a doctor based on the provided ID"
    )
    public ResponseEntity<?> updateDoctorById(@PathVariable int id, @RequestBody Doctor updatedDoctor) {
        Doctor doctor = doctorService.updateDoctorById(id, updatedDoctor);
        return new ResponseEntity<Doctor>(doctor, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable int id, @RequestBody Doctor doctor) {
        return doctorService.updateDoctor(id, doctor);
    }

    @GetMapping("/{id}")
<<<<<<< HEAD
    @Operation( summary = "Get Doctor by Id", description = "Returns the Doctor by Id" )
//    public Doctor getDoctorById(@PathVariable int id) {
//        return doctorService.getDoctorById(id);
//    }
    public ResponseEntity<?> getDoctorById(@PathVariable int id) {
    	Doctor doctor = doctorService.getDoctorById(id);
		return new ResponseEntity<Doctor>(doctor, HttpStatus.OK);
	}

    
//    public List<Doctor> getDoctorsBySpecialization(@PathVariable String specialization) {
//        return doctorService.getDoctorsBySpecialization(specialization);
//    }
=======
    public Doctor getDoctorById(@PathVariable int id) {
        return doctorService.getDoctorById(id);
    }
    
>>>>>>> 88000052c8b6eeb5fb28b03636594b7c1c5e2280
    @GetMapping("/specialization/{specialization}")
    @Operation( summary = "Get Doctor by specialization", description = "Returns doctor list with the specialization" )
    public ResponseEntity<?> getDoctorsBySpecialization(@PathVariable String specialization) {
    	Doctor doctor = doctorService.getDoctorsBySpecialization(specialization);
		return new ResponseEntity<Doctor>(doctor, HttpStatus.OK);
	}
    

    
//    public List<Doctor> getDoctorsByAvailableDay(@PathVariable String day) {
//        return doctorService.getDoctorsByAvailableDay(day);
//    }
    @GetMapping("/available/{day}")
    @Operation( summary = "Get Doctors by availability days", description = "Returns doctors list by available days" )
    public ResponseEntity<?> getDoctorsByAvailableDay(@PathVariable String specialization) {
    	Doctor doctor = doctorService.getDoctorsBySpecialization(specialization);
		return new ResponseEntity<Doctor>(doctor, HttpStatus.OK);
	}

    @GetMapping("/license/{licenseNo}")
    @Operation( summary = "Get Doctor by licenseNo", description = "Returns doctor licenseNo" )
    public ResponseEntity<?> getDoctorByLicenseNo(@PathVariable String licenseNo) {
    	Doctor doctor = doctorService.getDoctorByLicenseNo(licenseNo);
		return new ResponseEntity<Doctor>(doctor, HttpStatus.OK);
	}
//    public Doctor getDoctorByLicenseNo(@PathVariable String licenseNo) {
//        return doctorService.getDoctorByLicenseNo(licenseNo);
//    }
    
}