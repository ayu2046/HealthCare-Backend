package com.cts.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import com.cts.dto.DoctorResponseDTO;
import com.cts.dto.Patient;
@FeignClient(name = "USERMGMTSERVICE")
public interface UserClient {
	
    @GetMapping("/app2/api/v1/doctors/{doctorId}")
    DoctorResponseDTO getDoctorById(@PathVariable("doctorId") int id, @RequestHeader("Authorization") String authHeader);
    
    @GetMapping("/app2/api/v1/patients/{patientId}")
    Patient getPatientById(@PathVariable("patientId") long id, @RequestHeader("Authorization") String authHeader);
}
