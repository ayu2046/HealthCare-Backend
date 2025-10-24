package com.cts.service;

import com.cts.dto.FeedbackDTO;
import com.cts.entity.Doctor;
import com.cts.entity.Feedback;
import com.cts.entity.Patient;
import com.cts.exception.DoctorNotFoundException;
import com.cts.exception.PatientNotFoundException;
import com.cts.repository.DoctorRepository;
import com.cts.repository.FeedbackRepository;
import com.cts.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface FeedbackService {

 
    public Feedback saveFeedback(FeedbackDTO feedbackDTO) ;

    public List<Feedback> getAllFeedbacks() ;

    public Optional<Feedback> getFeedbackById(int id);

    public void deleteFeedback(int id) ;

    public List<Feedback> getFeedbacksByDoctor(String email);

    public List<Feedback> getFeedbacksByPatient(String email) ;
}