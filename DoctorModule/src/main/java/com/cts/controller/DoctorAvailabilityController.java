package com.cts.controller;

import com.cts.entity.DoctorUnavailability;
import com.cts.entity.DoctorExtraAvailability;
import com.cts.service.DoctorAvailabilityService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/doctors/{emailId}/availability")
@Tag(name = "Doctor Availability", description = "Manage doctor unavailability and extra availability for next week")
public class DoctorAvailabilityController {

    @Autowired
    DoctorAvailabilityService availabilityService;

    @PostMapping("/unavailable")
    @Operation(summary = "Declare Unavailability for Next Week")
    public ResponseEntity<DoctorUnavailability> declareUnavailability(@PathVariable String emailId,
                                                                      @RequestBody DoctorUnavailability request) {
        DoctorUnavailability saved = availabilityService.declareUnavailabilityForNextWeek(emailId, request);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/extra")
    @Operation(summary = "Add Extra Availability for Next Week")
    public ResponseEntity<DoctorExtraAvailability> addExtraAvailability(@PathVariable String emailId,
                                                                        @RequestBody DoctorExtraAvailability request) {
        DoctorExtraAvailability saved = availabilityService.addExtraAvailabilityForNextWeek(emailId, request);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/unavailable")
    public ResponseEntity<List<DoctorUnavailability>> getUnavailability(@PathVariable String emailId) {
        return ResponseEntity.ok(availabilityService.getUnavailabilityByEmail(emailId));
    }

    @GetMapping("/extra")
    public ResponseEntity<List<DoctorExtraAvailability>> getExtraAvailability(@PathVariable String emailId) {
        return ResponseEntity.ok(availabilityService.getExtraAvailabilityByEmail(emailId));
    }
}
