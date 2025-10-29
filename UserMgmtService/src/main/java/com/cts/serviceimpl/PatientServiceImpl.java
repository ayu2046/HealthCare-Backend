//package com.cts.serviceimpl;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.cts.dto.PatientDTO;
//import com.cts.entity.Patient;
//import com.cts.exceptions.PatientNotFoundException;
//import com.cts.repository.PatientRepository;
//import com.cts.service.PatientService;
//import com.cts.service.UsersService;
//
//@Service
//public class PatientServiceImpl implements PatientService {
//
//    @Autowired
//    private PatientRepository pRepo;
//
//    @Autowired
//    private UsersService usersService;
//
////    @Override
////    public Patient addPatient(PatientDTO dto) {
//////        Users existingUser = usersService.getUserByEmail(dto.getEmailId());
////        if (existingUser == null) {
////            throw new IllegalArgumentException("User not found with email: " + dto.getEmailId());
////        }
////
////        if (!"PATIENT".equalsIgnoreCase(existingUser.getUserType())) {
////            throw new IllegalArgumentException("User is not a valid patient. Found user_type: " + existingUser.getUserType());
////        }
////
////        Patient patient = new Patient();
////        patient.setUser(existingUser);
////        patient.setBloodType(dto.getBloodType());
////        patient.setEmergencyContact(dto.getEmergencyContact());
////        patient.setMedicalHistory(dto.getMedicalHistory());
////        patient.setAllergies(dto.getAllergies());
////        patient.setHomeAddress(dto.getHomeAddress());
////
////        return pRepo.save(patient);
////    }
//
//    @Override
//    public List<Patient> getAllPatients() {
//        return pRepo.findAll();
//    }
//
//    @Override
//    public Patient getPatientById(long id) {
//        return pRepo.findById(id)
//                .orElseThrow(() -> new PatientNotFoundException("Patient " + id + " is not found"));
//    }
//
////    @Override
////    public Patient updatePatient(Patient patient, long id) {
////        Patient existingPatient = pRepo.findById(id).orElse(null);
////        if (existingPatient == null) return null;
////
////        Users user = patient.getUser();
////        if (user == null || user.getEmailId() == null) {
////            throw new IllegalArgumentException("User information is missing.");
////        }
////
////        Users existingUser = usersService.getUserByEmail(user.getEmailId());
////        if (existingUser == null ) {
////            throw new IllegalArgumentException("User is not a valid patient.");
////        }
////
////        Patient conflict = pRepo.findByUser_EmailId(user.getEmailId());
////        if (conflict != null && conflict.getId() != id) {
////            throw new IllegalArgumentException("This user is already assigned to another patient.");
////        }
////
////        patient.setId(id);
////        patient.setUser(existingUser);
////        return pRepo.save(patient);
////    }
////}
