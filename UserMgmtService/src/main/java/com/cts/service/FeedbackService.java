package com.cts.service;

import com.cts.dto.FeedbackDTO;
import com.cts.dto.FeedbackResponseDTO;
import com.cts.entity.Doctor;
import com.cts.entity.Feedback;
import com.cts.entity.Patient;

import com.cts.repository.DoctorRepository;
import com.cts.repository.FeedbackRepository;
import com.cts.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface FeedbackService {

 
    public FeedbackResponseDTO saveFeedback(FeedbackDTO feedbackDTO, String authHeader) ;

    public List<FeedbackResponseDTO> getAllFeedbacks() ;

    public FeedbackResponseDTO getFeedbackById(int id);

    public void deleteFeedback(int id) ;

    public List<FeedbackResponseDTO> getFeedbacksByDoctor(int doctorId);
//
    public List<FeedbackResponseDTO> getFeedbacksByPatient(int patientId) ;
}