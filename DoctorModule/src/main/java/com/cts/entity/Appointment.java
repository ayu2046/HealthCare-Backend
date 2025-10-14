package com.cts.entity;
 
import java.time.LocalDate;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int appointmentId;
private LocalDate appointmentDate;
private String appointmentStatus;
private String appointmentType;
private String symptoms;
@ManyToOne
@JoinColumn(name="pid")
private Patient patient;
@ManyToOne
@JoinColumn(name="did")
private Doctor doctor;
}
 
 