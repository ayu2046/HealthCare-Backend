package com.cts.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cts.client.UserClient;
import com.cts.dto.PatientDTO;
import com.cts.dto.Role;
import com.cts.dto.TokenValidationResponse;
import com.cts.dto.UserRole;
import com.cts.entity.Patient;
import com.cts.entity.Users;
import com.cts.exception.PatientNotFoundException;
import com.cts.repository.PatientRepository;
import com.cts.service.PatientService;
import com.cts.service.UsersService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.transaction.Transactional;

@Service
public class PatientServiceImpl implements PatientService {

	private static final Logger logger = LoggerFactory.getLogger(PatientServiceImpl.class);

    @Autowired
    private PatientRepository pRepo;

    @Autowired
    private UsersService usersService;

    @Autowired
    private UserClient userClient;

    @Override
    @Transactional
    public PatientDTO addPatient(PatientDTO dto, String authHeader) {
  


    	// 🔐 Validate token
        TokenValidationResponse validateResponse = userClient.validateToken(authHeader);

        if (!validateResponse.isValid() || !validateResponse.getUserRole().equals(UserRole.PATIENT)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid or unauthorized token");
        }

        // ✅ Use token email instead of request body
        String tokenEmail = validateResponse.getEmailId();
        dto.setEmailId(tokenEmail);

        logger.info("Token validated for email: {}", tokenEmail);

        // 🔍 Fetch user and validate role
        Users existingUser = usersService.getUserByEmail(tokenEmail);
        if (existingUser == null) {
            throw new IllegalArgumentException("User not found with email: " + tokenEmail);
        }

        if (existingUser.getUserRole() != Role.PATIENT) {
            throw new IllegalArgumentException("User is not a valid patient. Found user_role: " + existingUser.getUserRole());
        }


        // 🏥 Create and save patient entity
        Patient patient = new Patient();
        patient.setUser(existingUser);
        patient.setBloodType(dto.getBloodType());
        patient.setEmergencyContact(dto.getEmergencyContact());
        patient.setMedicalHistory(dto.getMedicalHistory());
        patient.setAllergies(dto.getAllergies());
        patient.setHomeAddress(dto.getHomeAddress());

        Patient savedPatient = pRepo.save(patient);

        // 🔄 Build response DTO
        PatientDTO responseDTO = new PatientDTO();
        responseDTO.setEmailId(existingUser.getEmailId());
        responseDTO.setBloodType(savedPatient.getBloodType());
        responseDTO.setEmergencyContact(savedPatient.getEmergencyContact());
        responseDTO.setMedicalHistory(savedPatient.getMedicalHistory());
        responseDTO.setAllergies(savedPatient.getAllergies());
        responseDTO.setHomeAddress(savedPatient.getHomeAddress());

        return responseDTO;
    }



    @Override
    public List<Patient> getAllPatients() {
        return pRepo.findAll();
    }

    @Override
    public Patient getPatientById(long id) {
        return pRepo.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient " + id + " is not found"));
    }

    @Override
    public Patient updatePatient(Patient patient, long id) {
        Patient existingPatient = pRepo.findById(id).orElse(null);
        if (existingPatient == null) return null;

        Users user = patient.getUser();
        if (user == null || user.getEmailId() == null) {
            throw new IllegalArgumentException("User information is missing.");
        }

        Users existingUser = usersService.getUserByEmail(user.getEmailId());
        if (existingUser == null ) {
            throw new IllegalArgumentException("User is not a valid patient.");
        }

        Patient conflict = pRepo.findByUser_EmailId(user.getEmailId());
        if (conflict != null && conflict.getId() != id) {
            throw new IllegalArgumentException("This user is already assigned to another patient.");
        }

        patient.setId(id);
        patient.setUser(existingUser);
        return pRepo.save(patient);
    }





	


}
