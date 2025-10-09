package com.cts.repository;

import com.cts.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
    List<Feedback> findByDoctorUserEmailId(String email);
    List<Feedback> findByPatientUserEmailId(String email);
}