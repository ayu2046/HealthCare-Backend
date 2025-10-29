package com.cts.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cts.client.AuthClient;
import com.cts.dto.PatientDTO;
import com.cts.dto.TokenValidationResponse;
import com.cts.dto.UserResponse;
import com.cts.dto.UserRole;
import com.cts.entity.Patient;
import com.cts.exceptions.PatientNotFoundException;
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
    private AuthClient userClient;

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

    	// 🔍 Fetch user from external module via Feign
    	UserResponse  existingUser = userClient.getUserByEmail(tokenEmail);
    	if (existingUser == null) {
    	    throw new IllegalArgumentException("User not found with email: " + tokenEmail);
    	}

    	if (existingUser.getUserRole() != UserRole.PATIENT) {
    	    throw new IllegalArgumentException("User is not a valid patient. Found user_role: " + existingUser.getUserRole());
    	}

    	// 🏥 Create and save patient entity
    	Patient patient = new Patient();
    	patient.setEmailId(existingUser.getEmailId());  // Assuming Patient has emailId field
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
        if (existingPatient == null) {
            throw new IllegalArgumentException("Patient not found with ID: " + id);
        }

        // 🔍 Extract email from incoming patient object
        String emailId = patient.getEmailId(); // Assuming Patient has emailId field
        if (emailId == null || emailId.isBlank()) {
            throw new IllegalArgumentException("Email ID is missing.");
        }

        // 🌐 Fetch user info from external service via Feign
        UserResponse existingUser = userClient.getUserByEmail(emailId);
        if (existingUser == null || existingUser.getUserRole() != UserRole.PATIENT) {
            throw new IllegalArgumentException("User is not a valid patient.");
        }

        // ⚠️ Check for conflicting patient record
        Patient conflict = pRepo.findByEmailId(emailId);
        if (conflict != null && conflict.getId() != id) {
            throw new IllegalArgumentException("This user is already assigned to another patient.");
        }

        // 🛠️ Update patient record
        patient.setId(id);
        patient.setEmailId(emailId); // Set from validated user
        return pRepo.save(patient);
    }




	


}
