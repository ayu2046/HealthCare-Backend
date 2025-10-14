package com.cts.entity;

 
//import jakarta.persistence.DiscriminatorValue;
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
//@DiscriminatorValue("DOC")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
private int fee;
private String specialization;
private String experience;
private String licenseNo;
private String availableDays;
private String startTime;
private String endTime;
@OneToOne
@JoinColumn(name="email_id")
private Users user;
}
 
 