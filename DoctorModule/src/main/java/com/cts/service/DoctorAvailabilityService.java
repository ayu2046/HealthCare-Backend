package com.cts.service;

import com.cts.entity.DoctorUnavailability;
import com.cts.entity.DoctorExtraAvailability;

import java.util.List;

public interface DoctorAvailabilityService {

    DoctorUnavailability declareUnavailabilityForNextWeek(String emailId, DoctorUnavailability request);

    DoctorExtraAvailability addExtraAvailabilityForNextWeek(String emailId, DoctorExtraAvailability request);

    List<DoctorUnavailability> getUnavailabilityByEmail(String emailId);

    List<DoctorExtraAvailability> getExtraAvailabilityByEmail(String emailId);
}