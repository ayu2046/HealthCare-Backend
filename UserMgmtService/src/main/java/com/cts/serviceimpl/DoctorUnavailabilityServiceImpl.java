package com.cts.serviceimpl;

import com.cts.dto.DoctorUnavailabilityDTO;
import com.cts.entity.Doctor;
import com.cts.entity.DoctorUnavailability;
import com.cts.mapper.DoctorUnavailabilityMapper;
import com.cts.repository.DoctorUnavailabilityRepository;
import com.cts.repository.DoctorRepository;
import com.cts.service.DoctorUnavailabilityService;
import com.cts.exceptions.ResourceNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DoctorUnavailabilityServiceImpl implements DoctorUnavailabilityService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorUnavailabilityServiceImpl.class);

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorUnavailabilityRepository unavailabilityRepo;

    @Override
    public DoctorUnavailabilityDTO declareUnavailabilityForNextWeek(int doctorId, DoctorUnavailabilityDTO requestDto) {
        logger.info("Declaring unavailability for doctor with ID: {}", doctorId);

        Optional<Doctor> optionalDoctor = doctorRepository.findById((long) doctorId);
        if (optionalDoctor.isEmpty()) {
            logger.error("Doctor not found with ID: {}", doctorId);
            throw new ResourceNotFoundException("Doctor not found with ID: " + doctorId);
        }

        Doctor doctor = optionalDoctor.get();
        LocalDate today = LocalDate.now();
        LocalDate nextWeekStart = today.plusWeeks(1).with(java.time.DayOfWeek.MONDAY);
        LocalDate nextWeekEnd = nextWeekStart.plusDays(6);

        if (requestDto.getDate().isBefore(nextWeekStart) || requestDto.getDate().isAfter(nextWeekEnd)) {
            logger.warn("Unavailability date {} is outside next week's range", requestDto.getDate());
            throw new IllegalArgumentException("Unavailability must be within next week's range.");
        }

        DoctorUnavailability entity = DoctorUnavailabilityMapper.toEntity(requestDto, doctor);
        DoctorUnavailability savedEntity = unavailabilityRepo.save(entity);
        logger.info("Unavailability saved for doctor ID: {}", doctor.getId());

        return DoctorUnavailabilityMapper.toDTO(savedEntity);
    }

    @Override
    public List<DoctorUnavailabilityDTO> getUnavailabilityByDoctorId(int doctorId) {
        logger.info("Fetching unavailability for doctor with ID: {}", doctorId);
        List<DoctorUnavailability> entities = unavailabilityRepo.findByDoctor_Id((long) doctorId);
        return entities.stream()
                .map(DoctorUnavailabilityMapper::toDTO)
                .collect(Collectors.toList());
    }
}