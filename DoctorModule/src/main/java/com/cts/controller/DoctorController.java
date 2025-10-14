package com.cts.controller;


import com.cts.entity.Doctor;
import com.cts.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
		super();
		this.doctorService = doctorService;
	}

	@PostMapping("/{emailId}")
    public Doctor createDoctor(@RequestBody Doctor doctor, @PathVariable String emailId) {
        return doctorService.saveDoctor(doctor,emailId);
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }
    
    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable int id, @RequestBody Doctor doctor) {
        return doctorService.updateDoctor(id, doctor);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable int id) {
        return doctorService.getDoctorById(id);
    }
    
    @GetMapping("/specialization/{specialization}")
    public List<Doctor> getDoctorsBySpecialization(@PathVariable String specialization) {
        return doctorService.getDoctorsBySpecialization(specialization);
    }

    @GetMapping("/available/{day}")
    public List<Doctor> getDoctorsByAvailableDay(@PathVariable String day) {
        return doctorService.getDoctorsByAvailableDay(day);
    }

    @GetMapping("/license/{licenseNo}")
    public Doctor getDoctorByLicenseNo(@PathVariable String licenseNo) {
        return doctorService.getDoctorByLicenseNo(licenseNo);
    }
}