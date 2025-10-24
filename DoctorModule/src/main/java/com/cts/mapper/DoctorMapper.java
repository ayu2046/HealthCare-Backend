package com.cts.mapper;

import com.cts.dto.DoctorRequestDTO;
import com.cts.dto.DoctorResponseDTO;
import com.cts.entity.Doctor;

public class DoctorMapper {

    public static Doctor toEntity(DoctorRequestDTO dto) {
        Doctor doctor = new Doctor();
        doctor.setFee(dto.getFee());
        doctor.setSpecialization(dto.getSpecialization());
        doctor.setExperience(dto.getExperience());
        doctor.setLicenseNo(dto.getLicenseNo());
        doctor.setAvailableDays(dto.getAvailableDays());
        doctor.setStartTime(dto.getStartTime());
        doctor.setEndTime(dto.getEndTime());
        return doctor;
    }

    public static DoctorResponseDTO toResponseDTO(Doctor doctor) {
        DoctorResponseDTO dto = new DoctorResponseDTO();
        dto.setId(doctor.getId());
        dto.setFee(doctor.getFee());
        dto.setSpecialization(doctor.getSpecialization());
        dto.setExperience(doctor.getExperience());
        dto.setLicenseNo(doctor.getLicenseNo());
        dto.setAvailableDays(doctor.getAvailableDays());
        dto.setStartTime(doctor.getStartTime());
        dto.setEndTime(doctor.getEndTime());
        dto.setEmailId(doctor.getUser().getEmailId());
        return dto;
    }
}