package com.cts.controller;

import com.cts.dto.FeedbackDTO;
import com.cts.dto.FeedbackResponseDTO;
import com.cts.entity.Doctor;
import com.cts.entity.Feedback;
import com.cts.entity.Patient;
import com.cts.repository.DoctorRepository;
import com.cts.repository.PatientRepository;
import com.cts.service.FeedbackService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/feedbacks")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @PostMapping
    public ResponseEntity<FeedbackResponseDTO> saveFeedback(@RequestBody  @Valid FeedbackDTO feedbackDTO, @RequestHeader("Authorization") String authHeader) {
        // Validate input
//        if (feedback.getDoctor() == null || feedback.getPatient() == null) {
//            return ResponseEntity.badRequest().build();
//        }
//
//        // Fetch existing doctor and patient from DB
//        Doctor doctor = doctorRepository.findById(feedback.getDoctor().getId())
//            .orElseThrow(() -> new RuntimeException("Doctor not found"));
//
//        Patient patient = patientRepository.findById(feedback.getPatient().getId())
//            .orElseThrow(() -> new RuntimeException("Patient not found"));
//
//        // Set managed entities
//        feedback.setDoctor(doctor);
//        feedback.setPatient(patient);

        // Save feedback
        FeedbackResponseDTO savedFeedback = feedbackService.saveFeedback(feedbackDTO,authHeader);
        return new ResponseEntity(savedFeedback, HttpStatus.CREATED);
    }




    @GetMapping
    public ResponseEntity<List<FeedbackResponseDTO>> getAllFeedbacks() {
        return new ResponseEntity<>(feedbackService.getAllFeedbacks(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getFeedbackById(@PathVariable int id) {
    	FeedbackResponseDTO feedback = feedbackService.getFeedbackById(id);
    	if(feedback==null)
    		return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(feedback,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable int id) {
        feedbackService.deleteFeedback(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<FeedbackResponseDTO>> getFeedbacksByDoctor(@PathVariable int  doctorId) {
    	 return new ResponseEntity<>(feedbackService.getFeedbacksByDoctor(doctorId),HttpStatus.OK);

    }
//
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<FeedbackResponseDTO>> getFeedbacksByPatient(@PathVariable int patientId) {
        return new ResponseEntity<>(feedbackService.getFeedbacksByPatient(patientId),HttpStatus.OK);
    }
}