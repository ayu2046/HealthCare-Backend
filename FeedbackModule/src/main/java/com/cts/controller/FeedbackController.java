package com.cts.controller;

import com.cts.dto.FeedbackDTO;
import com.cts.entity.Doctor;
import com.cts.entity.Feedback;
import com.cts.entity.Patient;
import com.cts.repository.DoctorRepository;
import com.cts.repository.PatientRepository;
import com.cts.service.FeedbackService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @PostMapping
    public ResponseEntity<Feedback> saveFeedback(@RequestBody  @Valid FeedbackDTO feedbackDTO) {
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
        Feedback savedFeedback = feedbackService.saveFeedback(feedbackDTO);
        return ResponseEntity.ok(savedFeedback);
    }




    @GetMapping
    public ResponseEntity<List<Feedback>> getAllFeedbacks() {
        return ResponseEntity.ok(feedbackService.getAllFeedbacks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Feedback> getFeedbackById(@PathVariable int id) {
        Optional<Feedback> feedback = feedbackService.getFeedbackById(id);
        return feedback.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable int id) {
        feedbackService.deleteFeedback(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/doctor/{email}")
    public ResponseEntity<List<Feedback>> getFeedbacksByDoctor(@PathVariable String email) {
        return ResponseEntity.ok(feedbackService.getFeedbacksByDoctor(email));
    }

    @GetMapping("/patient/{email}")
    public ResponseEntity<List<Feedback>> getFeedbacksByPatient(@PathVariable String email) {
        return ResponseEntity.ok(feedbackService.getFeedbacksByPatient(email));
    }
}