package com.cts.serviceimpl;

import com.cts.entity.Doctor;
import com.cts.entity.DoctorUnavailability;
import com.cts.entity.DoctorExtraAvailability;
import com.cts.repository.DoctorUnavailabilityRepository;
import com.cts.repository.DoctorExtraAvailabilityRepository;
import com.cts.repository.DoctorRepository;
import com.cts.service.DoctorAvailabilityService;
import com.cts.exceptions.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorAvailabilityServiceImpl implements DoctorAvailabilityService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorUnavailabilityRepository unavailabilityRepo;

    @Autowired
    private DoctorExtraAvailabilityRepository extraAvailabilityRepo;

    @Override
    public DoctorUnavailability declareUnavailabilityForNextWeek(String emailId, DoctorUnavailability request) {
        Optional<Doctor> optionalDoctor = doctorRepository.findByUserEmailId(emailId);
        if (optionalDoctor.isEmpty()) {
            throw new ResourceNotFoundException(emailId);
        }

        Doctor doctor = optionalDoctor.get();
        LocalDate today = LocalDate.now();
        LocalDate nextWeekStart = today.plusWeeks(1).with(java.time.DayOfWeek.MONDAY);
        LocalDate nextWeekEnd = nextWeekStart.plusDays(6);

        if (request.getDate().isBefore(nextWeekStart) || request.getDate().isAfter(nextWeekEnd)) {
            throw new IllegalArgumentException("Unavailability must be within next week's range.");
        }

        request.setDoctor(doctor);
        return unavailabilityRepo.save(request);
    }

    @Override
    public DoctorExtraAvailability addExtraAvailabilityForNextWeek(String emailId, DoctorExtraAvailability request) {
        Optional<Doctor> optionalDoctor = doctorRepository.findByUserEmailId(emailId);
        if (optionalDoctor.isEmpty()) {
            throw new ResourceNotFoundException(emailId);
        }

        Doctor doctor = optionalDoctor.get();
        LocalDate today = LocalDate.now();
        LocalDate nextWeekStart = today.plusWeeks(1).with(java.time.DayOfWeek.MONDAY);
        LocalDate nextWeekEnd = nextWeekStart.plusDays(6);

        if (request.getDate().isBefore(nextWeekStart) || request.getDate().isAfter(nextWeekEnd)) {
            throw new IllegalArgumentException("Extra availability must be within next week's range.");
        }

        request.setDoctor(doctor);
        return extraAvailabilityRepo.save(request);
    }

    @Override
    public List<DoctorUnavailability> getUnavailabilityByEmail(String emailId) {
        return unavailabilityRepo.findByDoctor_User_EmailId(emailId);
    }

    @Override
    public List<DoctorExtraAvailability> getExtraAvailabilityByEmail(String emailId) {
        return extraAvailabilityRepo.findByDoctor_User_EmailId(emailId);
    }
}