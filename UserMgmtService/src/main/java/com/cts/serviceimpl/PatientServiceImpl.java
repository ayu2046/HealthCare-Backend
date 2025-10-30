package com.cts.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cts.client.AuthClient;
import com.cts.dto.PatientDTO;
import com.cts.dto.TokenValidationResponse;
import com.cts.dto.UserResponse;
import com.cts.dto.UserRole;
import com.cts.entity.Doctor;
import com.cts.entity.Patient;
import com.cts.exceptions.PatientNotFoundException;
import com.cts.mapper.DoctorMapper;
import com.cts.repository.PatientRepository;
import com.cts.service.PatientService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.transaction.Transactional;

@Service
public class PatientServiceImpl implements PatientService {

	private static final Logger logger = LoggerFactory.getLogger(PatientServiceImpl.class);

	@Autowired
	private PatientRepository pRepo;

	@Autowired
	private AuthClient userClient;

	@Override
	@Transactional
	public PatientDTO addPatient(PatientDTO dto, String authHeader) {

		TokenValidationResponse validateResponse = userClient.validateToken(authHeader);
		String emailId = validateResponse.getEmailId();
		logger.info("Attempting to save patient for email: {}", emailId);

		if (!validateResponse.isValid() || !validateResponse.getUserRole().equals(UserRole.PATIENT))
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token");

		if (!validateResponse.getUserRole().equals(UserRole.PATIENT))
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");

		Patient existingPatient = pRepo.findByEmailId(emailId);
		if (existingPatient != null) {
			logger.warn("Patient profile already exists for email: {}", emailId);
			throw new ResponseStatusException(HttpStatus.CONFLICT,
					"Patient profile already exists for email: " + emailId);
		}

		Patient patient = new Patient();
		patient.setEmailId(emailId); 
		patient.setBloodType(dto.getBloodType());
		patient.setEmergencyContact(dto.getEmergencyContact());
		patient.setMedicalHistory(dto.getMedicalHistory());
		patient.setAllergies(dto.getAllergies());
		patient.setHomeAddress(dto.getHomeAddress());

		Patient savedPatient = pRepo.save(patient);

	
		PatientDTO responseDTO = new PatientDTO();
		responseDTO.setEmailId(savedPatient.getEmailId());
		responseDTO.setBloodType(savedPatient.getBloodType());
		responseDTO.setEmergencyContact(savedPatient.getEmergencyContact());
		responseDTO.setMedicalHistory(savedPatient.getMedicalHistory());
		responseDTO.setAllergies(savedPatient.getAllergies());
		responseDTO.setHomeAddress(savedPatient.getHomeAddress());

		logger.info("Patient saved successfully for email: {}", emailId);

		return responseDTO;
	}

	@Override
	public List<Patient> getAllPatients() {
		return pRepo.findAll();
	}

	@Override
	public Patient getPatientById(long id) {
		return pRepo.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient " + id + " is not found"));
	}

	@Override
	
	public Patient updatePatient(Patient patient, long id, String authHeader) {
	    Patient existingPatient = pRepo.findById(id).orElse(null);
	    if (existingPatient == null) {
	        throw new IllegalArgumentException("Patient not found with ID: " + id);
	    }

	    // 🔍 Extract email from incoming patient object
	    String emailId = patient.getEmailId();
	    if (emailId == null || emailId.isBlank()) {
	        throw new IllegalArgumentException("Email ID is missing.");
	    }

	    // 🌐 Fetch user info from external service via Feign with Authorization header
	    UserResponse existingUser = userClient.getUserByEmail(emailId, authHeader);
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
