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
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public int getFee() {
	return fee;
}
public void setFee(int fee) {
	this.fee = fee;
}
public String getSpecialization() {
	return specialization;
}
public void setSpecialization(String specialization) {
	this.specialization = specialization;
}
public String getExperience() {
	return experience;
}
public void setExperience(String experience) {
	this.experience = experience;
}
public String getLicenseNo() {
	return licenseNo;
}
public void setLicenseNo(String licenseNo) {
	this.licenseNo = licenseNo;
}
public String getAvailableDays() {
	return availableDays;
}
public void setAvailableDays(String availableDays) {
	this.availableDays = availableDays;
}
public String getStartTime() {
	return startTime;
}
public void setStartTime(String startTime) {
	this.startTime = startTime;
}
public String getEndTime() {
	return endTime;
}
public void setEndTime(String endTime) {
	this.endTime = endTime;
}
public Users getUser() {
	return user;
}
public void setUser(Users user) {
	this.user = user;
}


}
 
 