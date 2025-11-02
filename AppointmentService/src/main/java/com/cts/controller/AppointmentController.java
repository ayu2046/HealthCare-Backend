package com.cts.controller;

import com.cts.dto.AppointmentDTO;
import com.cts.entity.Appointment;
import com.cts.service.AppointmentService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "APPOINTMENT MODULE", description = "Operations related to appointment")
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;
    
    private static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);
    
    @PostMapping("/book")
    public ResponseEntity<?> bookAppointment(@Valid @RequestBody AppointmentDTO dto,
                                             @RequestHeader("Authorization") String authHeader) {
        try {
            AppointmentDTO saved = appointmentService.bookAppointment(dto, authHeader);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            logger.error("Unexpected error while booking appointment", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Unexpected error occurred.");
        }
    }



    // Get appointment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointment(@PathVariable long id, @RequestHeader("Authorization") String authHeader) {
        Appointment appointment = appointmentService.getAppointmentById(id, authHeader);
        return ResponseEntity.ok(appointment);
    }

    // Update appointment by ID
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(@PathVariable long id,
                                                         @RequestBody Appointment updatedAppointment, @RequestHeader("Authorization") String authHeader) {
        Appointment appointment = appointmentService.updateAppointment(id, updatedAppointment, authHeader);
        return ResponseEntity.ok(appointment);
    }
}
