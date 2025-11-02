package com.cts.controller;

import com.cts.dto.DoctorUnavailabilityRequestDTO;
import com.cts.dto.DoctorUnavailabilityResponseDTO;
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
    private DoctorUnavailabilityService unavailabilityService;

    @PostMapping("/{doctorId}/unavailable")
    @Operation(summary = "Declare Unavailability for Next Week", description = "Declare a doctor's unavailability for a specific day in the upcoming week.")
    public ResponseEntity<DoctorUnavailabilityResponseDTO> declareUnavailability(
            @PathVariable int doctorId,
            @RequestBody DoctorUnavailabilityRequestDTO requestDto) {

        DoctorUnavailabilityResponseDTO savedDto = unavailabilityService.declareUnavailabilityForNextWeek(doctorId, requestDto);
        return ResponseEntity.ok(savedDto);
    }

    @GetMapping("/{doctorId}")
    @Operation(summary = "Get Unavailability by Doctor ID", description = "Retrieve all unavailability records for a specific doctor.")
    public ResponseEntity<List<DoctorUnavailabilityResponseDTO>> getUnavailability(@PathVariable int doctorId) {
        List<DoctorUnavailabilityResponseDTO> unavailabilityList = unavailabilityService.getUnavailabilityByDoctorId(doctorId);
        return ResponseEntity.ok(unavailabilityList);
    }
}
