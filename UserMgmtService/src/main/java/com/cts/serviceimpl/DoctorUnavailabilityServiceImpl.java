package com.cts.serviceimpl;

import com.cts.dto.DoctorUnavailabilityRequestDTO;
import com.cts.dto.DoctorUnavailabilityResponseDTO;
import com.cts.entity.Doctor;
import com.cts.entity.DoctorUnavailability;
import com.cts.exceptions.ResourceNotFoundException;
import com.cts.mapper.DoctorUnavailabilityMapper;
import com.cts.repository.DoctorRepository;
import com.cts.repository.DoctorUnavailabilityRepository;
import com.cts.service.DoctorUnavailabilityService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import java.util.stream.Collectors;

@Service
public class DoctorUnavailabilityServiceImpl implements DoctorUnavailabilityService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorUnavailabilityServiceImpl.class);

    private final DoctorRepository doctorRepository;
    private final DoctorUnavailabilityRepository unavailabilityRepo;
    private final DoctorUnavailabilityMapper mapper;

    public DoctorUnavailabilityServiceImpl(
            DoctorRepository doctorRepository,
            DoctorUnavailabilityRepository unavailabilityRepo) {
        this.doctorRepository = doctorRepository;
        this.unavailabilityRepo = unavailabilityRepo;
        this.mapper = new DoctorUnavailabilityMapper(); // instantiate generic mapper
    }

    @Override
    public DoctorUnavailabilityResponseDTO declareUnavailabilityForNextWeek(int doctorId, DoctorUnavailabilityRequestDTO requestDto) {
        logger.info("Declaring unavailability for doctor with ID: {}", doctorId);

        Doctor doctor = doctorRepository.findById((long) doctorId)
                .orElseThrow(() -> {
                    logger.error("Doctor not found with ID: {}", doctorId);
                    return new ResourceNotFoundException("Doctor not found with ID: " + doctorId);
                });

        LocalDate today = LocalDate.now();
        LocalDate nextWeekStart = today.plusWeeks(1).with(java.time.DayOfWeek.MONDAY);
        LocalDate nextWeekEnd = nextWeekStart.plusDays(6);

        if (requestDto.getDate().isBefore(nextWeekStart) || requestDto.getDate().isAfter(nextWeekEnd)) {
            logger.warn("Unavailability date {} is outside next week's range", requestDto.getDate());
            throw new IllegalArgumentException("Unavailability must be within next week's range.");
        }

        DoctorUnavailability entity = DoctorUnavailabilityMapper.toEntity(requestDto, doctor);
        DoctorUnavailability savedEntity = null;
		try {
			savedEntity = unavailabilityRepo.save(entity);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        logger.info("Unavailability saved for doctor ID: {}", doctorId);

        return mapper.toDTO(savedEntity);
    }

    @Override
    public List<DoctorUnavailabilityResponseDTO> getUnavailabilityByDoctorId(int doctorId) {
        logger.info("Fetching unavailability for doctor with ID: {}", doctorId);
        List<DoctorUnavailability> entities = unavailabilityRepo.findByDoctor_Id((long) doctorId);
        return entities.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}
