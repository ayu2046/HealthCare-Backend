package com.cts.dto;

import java.time.LocalDate;

public class AppointmentDTO {
    private Long id;
    private LocalDate appointmentDate;
    private String timeSlot;
    private String appointmentType;
    private String symptoms;
    private String additionalNotes;
    private String doctorEmailId;
    private String patientEmailId;
  

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getAppointmentType() {
        return appointmentType;
    }

    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getAdditionalNotes() {
        return additionalNotes;
    }

    public void setAdditionalNotes(String additionalNotes) {
        this.additionalNotes = additionalNotes;
    }

    public String getDoctorEmailId() {
        return doctorEmailId;
    }

    public void setDoctorEmailId(String doctorEmailId) {
        this.doctorEmailId = doctorEmailId;
    }

   

    public String getPatientEmailId() {
        return patientEmailId;
    }

    public void setPatientEmailId(String patientEmailId) {
        this.patientEmailId = patientEmailId;
    }

    
	@Override
	public String toString() {
		return "AppointmentDTO [id=" + id + ", appointmentDate=" + appointmentDate + ", timeSlot=" + timeSlot
				+ ", appointmentType=" + appointmentType + ", symptoms=" + symptoms + ", additionalNotes="
				+ additionalNotes + ", doctorEmailId=" + doctorEmailId + ", patientEmailId=" + patientEmailId + "]";
	}
}
