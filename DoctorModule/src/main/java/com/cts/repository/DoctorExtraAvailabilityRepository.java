package com.cts.repository;

import com.cts.entity.DoctorExtraAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DoctorExtraAvailabilityRepository extends JpaRepository<DoctorExtraAvailability, Long> {
    List<DoctorExtraAvailability> findByDoctor_User_EmailId(String emailId);
}