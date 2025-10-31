package com.cts.service;

import com.cts.dto.AppointmentDTO;
import com.cts.entity.Appointment;

public interface AppointmentService {
    AppointmentDTO bookAppointment(AppointmentDTO dto, String authHeader);
    Appointment getAppointmentById(long id, String authHeader);
    Appointment updateAppointment(long id, Appointment updatedAppointment, String authHeader);
}
