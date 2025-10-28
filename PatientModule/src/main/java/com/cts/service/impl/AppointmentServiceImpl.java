package com.cts.service.impl;

import com.cts.dto.AppointmentDTO;
import com.cts.entity.Appointment;
import com.cts.entity.Doctor;
import com.cts.entity.Patient;
import com.cts.entity.Users;
import com.cts.repository.AppointmentRepository;
import com.cts.repository.DoctorRepository;
import com.cts.repository.PatientRepository;
import com.cts.service.AppointmentService;
import com.cts.service.UsersService;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private UsersService usersService;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public AppointmentDTO bookAppointment(AppointmentDTO dto) {
        Users doctorUser = usersService.getUserByEmail(dto.getDoctorEmailId());
        Users patientUser = usersService.getUserByEmail(dto.getPatientEmailId());

        if (doctorUser == null || patientUser == null) {
            throw new IllegalArgumentException("Doctor or Patient user not found.");
        }

        Doctor doctor = doctorRepository.findByUser(doctorUser);
        Patient patient = patientRepository.findByUser(patientUser);

        if (doctor == null || patient == null) {
            throw new IllegalArgumentException("Doctor or Patient entity not found.");
        }

        // Check doctor's availability
        String requestedDay = dto.getAppointmentDate().getDayOfWeek().name(); // e.g., "MONDAY"
        String availableDays = doctor.getAvailableDays(); // e.g., "Monday,Wednesday,Friday"

        boolean isAvailable = Arrays.stream(availableDays.split(","))
            .map(String::trim)
            .map(String::toUpperCase)
            .anyMatch(day -> day.equals(requestedDay));

        if (!isAvailable) {
            throw new IllegalArgumentException("Doctor is not available on " + requestedDay);
        }

        // Save appointment
        Appointment appointment = new Appointment();
        appointment.setAppointmentDate(dto.getAppointmentDate());
        appointment.setTimeSlot(dto.getTimeSlot());
        appointment.setAppointmentType(dto.getAppointmentType());
        appointment.setSymptoms(dto.getSymptoms());
        appointment.setAdditionalNotes(dto.getAdditionalNotes());
        appointment.setDoctor(doctor);
        appointment.setDoctorName(doctorUser.getName());
        appointment.setPatient(patient);
        appointment.setPatientName(patientUser.getName());

        Appointment saved = appointmentRepository.save(appointment);

        AppointmentDTO response = new AppointmentDTO();
        response.setId(saved.getId());
        response.setAppointmentDate(saved.getAppointmentDate());
        response.setTimeSlot(saved.getTimeSlot());
        response.setAppointmentType(saved.getAppointmentType());
        response.setSymptoms(saved.getSymptoms());
        response.setAdditionalNotes(saved.getAdditionalNotes());
        response.setDoctorEmailId(doctorUser.getEmailId());
        response.setPatientEmailId(patientUser.getEmailId());

        return response;
    }


    @Override
    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));
    }

    @Override
    public Appointment updateAppointment(Long id, Appointment updatedAppointment) {
        Appointment existing = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));

        existing.setAppointmentDate(updatedAppointment.getAppointmentDate());
        existing.setTimeSlot(updatedAppointment.getTimeSlot());
        existing.setAppointmentType(updatedAppointment.getAppointmentType());
        existing.setSymptoms(updatedAppointment.getSymptoms());
        existing.setAdditionalNotes(updatedAppointment.getAdditionalNotes());
        existing.setDoctor(updatedAppointment.getDoctor());
        existing.setPatient(updatedAppointment.getPatient());

        return appointmentRepository.save(existing);
    }
}
