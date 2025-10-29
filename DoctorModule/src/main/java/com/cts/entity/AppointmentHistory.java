 
package com.cts.entity;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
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
}
 
 