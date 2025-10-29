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

@Service
public class FeedbackServiceImpl implements FeedbackService {

	private FeedbackRepository feedbackRepository;
	private PatientRepository patientRepository;
	private DoctorRepository doctorRepository;
	
	public FeedbackServiceImpl(FeedbackRepository feedbackRepository, PatientRepository patientRepository,
			DoctorRepository doctorRepository) {
		super();
		this.feedbackRepository = feedbackRepository;
		this.patientRepository = patientRepository;
		this.doctorRepository = doctorRepository;
	}

	

	public Feedback saveFeedback(FeedbackDTO feedbackDTO) {
		// use feedbackDTO in place of feedback
//    	
//        //check doctor id , if not throw exception
//    	// check patient id , if not throw exception
//    	// set doctor and patient in feedback object
//    	//return feedbackRepository.save(feedback);
		Feedback feedback = new Feedback();

		if (feedbackDTO.getPatientid() == 0 || feedbackDTO.getDoctorid() == 0) {
			throw new IllegalArgumentException("Doctor or Patient information is missing in the feedback.");
		}

		int patientId = feedbackDTO.getPatientid();
		int doctorId = feedbackDTO.getDoctorid();
		Doctor doctor = doctorRepository.findById(doctorId)
				.orElseThrow(() -> new DoctorNotFoundException("Doctor with ID " + doctorId + " not found"));

		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new PatientNotFoundException("Patient with ID " + patientId + " not found"));
        
		if(feedbackDTO.getNotes().contains("bad") || feedbackDTO.getNotes().contains("dog")){
			throw new DoctorNotFoundException("Feedback contains wrong words");
		}
		
		feedback.setDoctor(doctor);
		feedback.setPatient(patient);
		feedback.setNotes(feedbackDTO.getNotes());
		feedback.setRating(feedbackDTO.getRating());

		return feedbackRepository.save(feedback);

	}
//public Feedback saveFeedback(FeedbackDTO feedbackDTO) {
//    Doctor doctor = doctorRepository.findById(feedbackDTO.getDoctorId())
//        .orElseThrow(() -> new DoctorNotFoundException("Doctor not found"));
//
//    Patient patient = patientRepository.findById(feedbackDTO.getPatientId())
//        .orElseThrow(() -> new PatientNotFoundException("Patient not found"));
//
//    Feedback feedback = new Feedback();
//    feedback.setDoctor(doctor);
//    feedback.setPatient(patient);
//    feedback.setNotes(feedbackDTO.getNotes());
//    feedback.setRating(feedbackDTO.getRating());
//
//    return feedbackRepository.save(feedback);
//}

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
		return feedbackRepository.findByDoctorUserEmailId(email);
	}

	public List<Feedback> getFeedbacksByPatient(String email) {
		return feedbackRepository.findByPatientUserEmailId(email);
	}
}