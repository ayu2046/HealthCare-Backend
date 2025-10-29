package com.cts.service;

import com.cts.dto.AppointmentDTO;
import com.cts.entity.Appointment;

public interface AppointmentService {
    AppointmentDTO bookAppointment(AppointmentDTO dto);
    Appointment getAppointmentById(Long id);
    Appointment updateAppointment(Long id, Appointment updatedAppointment);
}
