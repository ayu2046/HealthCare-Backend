package com.cts.service.impl;

import com.cts.client.AuthClient;
import com.cts.client.UserClient;
import com.cts.dto.*;
import com.cts.entity.Appointment;
import com.cts.mapper.AppointmentMapper;
import com.cts.repository.AppointmentRepository;
import com.cts.service.AppointmentService;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private AppointmentMapper appointmentMapper;
    private final AppointmentRepository appointmentRepository;
    private final AuthClient authClient;
    private final UserClient userClient;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository, UserClient userClient, AuthClient authClient, AppointmentMapper appointmentMapper) {
		this.appointmentRepository = appointmentRepository;
		this.authClient = authClient;
		this.userClient = userClient;
        this.appointmentMapper = appointmentMapper;
	}


    @Override
    public AppointmentDTO bookAppointment(AppointmentDTO dto, String authHeader) {
        TokenValidationResponse authClientResponse = authClient.validateToken(authHeader);

        if (!authClientResponse.isValid())
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token");

        if (!authClientResponse.getUserRole().equals(UserRole.PATIENT))
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");

        DoctorResponseDTO doctorUser = userClient.getDoctorById(dto.getDoctorId(), authHeader);
        Patient patientUser = userClient.getPatientById(dto.getPatientId(), authHeader);

        if (doctorUser == null || patientUser == null) {
            throw new IllegalArgumentException("Doctor or Patient user not found.");
        }

        String requestedDay = dto.getAppointmentDate().getDayOfWeek().name();
        String availableDays = doctorUser.getAvailableDays();

        boolean isAvailable = Arrays.stream(availableDays.split(","))
            .map(String::trim)
            .map(String::toUpperCase)
            .anyMatch(day -> day.equals(requestedDay));

        if (!isAvailable) {
            throw new IllegalArgumentException("Doctor is not available on " + requestedDay);
        }

        Appointment appointment = new Appointment();
        appointment.setAppointmentDate(dto.getAppointmentDate());
        appointment.setTimeSlot(dto.getTimeSlot());
        appointment.setAppointmentType(dto.getAppointmentType());
        appointment.setSymptoms(dto.getSymptoms());
        appointment.setAdditionalNotes(dto.getAdditionalNotes());
        appointment.setDoctorId(dto.getDoctorId());
        appointment.setPatientId(dto.getPatientId());

        Appointment saved = appointmentRepository.save(appointment);

        AppointmentDTO response = new AppointmentDTO();
        response.setId(saved.getId());
        response.setAppointmentDate(saved.getAppointmentDate());
        response.setTimeSlot(saved.getTimeSlot());
        response.setAppointmentType(saved.getAppointmentType());
        response.setSymptoms(saved.getSymptoms());
        response.setAdditionalNotes(saved.getAdditionalNotes());
        response.setDoctorId(saved.getDoctorId());
        response.setPatientId(saved.getPatientId());

        return response;
    }

    @Override
    public Appointment getAppointmentById(long id, String authHeader) {
    	
    	TokenValidationResponse authClientResponse = authClient.validateToken(authHeader);
    	
    	
		
		if (!authClientResponse.isValid())
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token");
		
		Appointment appointment = appointmentRepository.findById(id)
		        .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));
		
		DoctorResponseDTO doctorUser = userClient.getDoctorById(appointment.getDoctorId(), authHeader);
		Patient patientUser = userClient.getPatientById(appointment.getPatientId(), authHeader);
		
		

		if (!authClientResponse.getEmailId().equals(doctorUser.getEmailId()) && !authClientResponse.getEmailId().equals(patientUser.getEmailId()))
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied");
		
        return appointment;
    }

    @Override
    public Appointment updateAppointment(long id, Appointment updatedAppointment, String authHeader) {
    	
     TokenValidationResponse authClientResponse = authClient.validateToken(authHeader);
		
		if (!authClientResponse.isValid())
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token");
		
		Appointment appointment = appointmentRepository.findById(id)
		        .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));
        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));

        existing.setAppointmentDate(updatedAppointment.getAppointmentDate());
        existing.setTimeSlot(updatedAppointment.getTimeSlot());
        existing.setAppointmentType(updatedAppointment.getAppointmentType());
        existing.setSymptoms(updatedAppointment.getSymptoms());
        existing.setAdditionalNotes(updatedAppointment.getAdditionalNotes());


        return appointmentRepository.save(existing);
    }

    @Override
    public List<AppointmentResponseDTO> getAllAppointments(String authHeader) {
        TokenValidationResponse authClientResponse = authClient.validateToken(authHeader);

        if (!authClientResponse.isValid())
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token");

        List<Appointment> appointments = appointmentRepository.findAll();

        return appointments.stream()
                .map(appointment -> {
                    AppointmentResponseDTO dto = appointmentMapper.toResponseDTO(appointment);
                    DoctorResponseDTO doctor = userClient.getDoctorById(appointment.getDoctorId(), authHeader);
                    Patient patient = userClient.getPatientById(appointment.getPatientId(), authHeader);

                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAppointmentById(long id, String authHeader) {
        TokenValidationResponse authClientResponse = authClient.validateToken(authHeader);

        if (!authClientResponse.isValid())
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token");

        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found with ID: " + id));

        appointmentRepository.delete(appointment);
    }

}
