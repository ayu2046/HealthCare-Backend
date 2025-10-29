package com.cts.service;

import com.cts.dto.DoctorUnavailabilityDTO;

import java.util.List;

public interface DoctorUnavailabilityService {

    DoctorUnavailabilityDTO declareUnavailabilityForNextWeek(int doctorId, DoctorUnavailabilityDTO requestDto);

    List<DoctorUnavailabilityDTO> getUnavailabilityByDoctorId(int doctorId);
}