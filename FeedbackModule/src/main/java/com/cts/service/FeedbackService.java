package com.cts.service;

import com.cts.entity.Feedback;
import com.cts.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAll();
    }

    public Optional<Feedback> getFeedbackById(int id) {
        return feedbackRepository.findById(id);
    }

    public void deleteFeedback(int id) {
        feedbackRepository.deleteById(id);
    }

    public List<Feedback> getFeedbacksByDoctor(String email) {
        return feedbackRepository.findByDoctorUserEmailId(email) ;
    }

    public List<Feedback> getFeedbacksByPatient(String email) {
        return feedbackRepository.findByPatientUserEmailId(email);
    }
}