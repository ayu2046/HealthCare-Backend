package com.cts.controller;

import com.cts.dto.DoctorUnavailabilityDTO;
import com.cts.service.DoctorUnavailabilityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/doctors/availability")
@Tag(name = "Doctor Availability", description = "Manage doctor unavailability for next week")
public class DoctorUnavailabilityController {

    @Autowired
    DoctorUnavailabilityService unavailabilityService;

    @PostMapping("/{doctorId}/unavailable")
    @Operation(summary = "Declare Unavailability for Next Week")
    public ResponseEntity<DoctorUnavailabilityDTO> declareUnavailability(@PathVariable int doctorId,
                                                                         @RequestBody DoctorUnavailabilityDTO requestDto) {
        requestDto.setDoctorId(doctorId);
        DoctorUnavailabilityDTO savedDto = unavailabilityService.declareUnavailabilityForNextWeek(doctorId, requestDto);
        return ResponseEntity.ok(savedDto);
    }

    @GetMapping("/{doctorId}")
    @Operation(summary = "Get Unavailability by Doctor ID")
    public ResponseEntity<List<DoctorUnavailabilityDTO>> getUnavailability(@PathVariable int doctorId) {
        List<DoctorUnavailabilityDTO> unavailabilityList = unavailabilityService.getUnavailabilityByDoctorId(doctorId);
        return ResponseEntity.ok(unavailabilityList);
    }
}
