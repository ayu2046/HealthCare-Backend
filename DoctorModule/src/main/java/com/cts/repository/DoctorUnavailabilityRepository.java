package com.cts.repository;

import com.cts.entity.DoctorUnavailability;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DoctorUnavailabilityRepository extends JpaRepository<DoctorUnavailability, Long> {
    List<DoctorUnavailability> findByDoctor_User_EmailId(String emailId);
}