package com.cts.mapper;

import com.cts.dto.DoctorUnavailabilityDTO;
import com.cts.entity.Doctor;
import com.cts.entity.DoctorUnavailability;

public class DoctorUnavailabilityMapper {

    public static DoctorUnavailability toEntity(DoctorUnavailabilityDTO dto, Doctor doctor) {
        DoctorUnavailability entity = new DoctorUnavailability();
        entity.setId(dto.getId());
        entity.setDate(dto.getDate());
        entity.setReason(dto.getReason());
        entity.setDoctor(doctor);
        entity.setCreatedAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : entity.getCreatedAt());
        return entity;
    }

    public static DoctorUnavailabilityDTO toDTO(DoctorUnavailability entity) {
        DoctorUnavailabilityDTO dto = new DoctorUnavailabilityDTO();
        dto.setId(entity.getId());
        dto.setDate(entity.getDate());
        dto.setReason(entity.getReason());
        dto.setDoctorId(entity.getDoctor().getId());
        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }
}