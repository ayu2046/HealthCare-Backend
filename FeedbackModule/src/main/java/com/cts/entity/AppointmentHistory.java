 
package com.cts.entity;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
 
@Entity
public class AppointmentHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int historyId;
	private String prescription;
	private String remarks;
	private String vitalSigns;
	@OneToOne
	@JoinColumn(name="aid")
	private Appointment appointment;
	public int getHistoryId() {
		return historyId;
	}
	public void setHistoryId(int historyId) {
		this.historyId = historyId;
	}
	public String getPrescription() {
		return prescription;
	}
	public void setPrescription(String prescription) {
		this.prescription = prescription;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getVitalSigns() {
		return vitalSigns;
	}
	public void setVitalSigns(String vitalSigns) {
		this.vitalSigns = vitalSigns;
	}
	public Appointment getAppointment() {
		return appointment;
	}
	public void setAppointment(Appointment appointment) {
		this.appointment = appointment;
	}
	
}
 
 