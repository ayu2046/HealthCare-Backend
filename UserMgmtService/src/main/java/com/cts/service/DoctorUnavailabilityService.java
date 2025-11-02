package com.cts.service;

import com.cts.dto.DoctorUnavailabilityRequestDTO;
import com.cts.dto.DoctorUnavailabilityResponseDTO;

import java.util.List;

public interface DoctorUnavailabilityService {

    DoctorUnavailabilityResponseDTO declareUnavailabilityForNextWeek(int doctorId, DoctorUnavailabilityRequestDTO requestDto);

    List<DoctorUnavailabilityResponseDTO> getUnavailabilityByDoctorId(int doctorId);
}
