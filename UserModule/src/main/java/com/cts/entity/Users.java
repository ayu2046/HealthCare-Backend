package com.cts.entity;

import java.time.LocalDate;

import com.cts.dto.Role;
import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import lombok.ToString;


@Entity
@Table(name = "users")
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@ToString
public class Users {
    @Id
    @Column(name = "email_id", nullable = false)
    private String emailId;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role userRole;

    private String name;
    private String dateOfBirth;
    private String gender;
    private String phoneNumber;
    private String address;
    private String avatar;

    private boolean status = true;
    private LocalDate registeredOn = LocalDate.now();
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Role getUserRole() {
		return userRole;
	}
	public void setUserRole(Role userRole) {
		this.userRole = userRole;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getAvatar() {
		return avatar;
	}
	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public LocalDate getRegisteredOn() {
		return registeredOn;
	}
	public void setRegisteredOn(LocalDate registeredOn) {
		this.registeredOn = registeredOn;
	}
	@Override
	public String toString() {
		return "Users [emailId=" + emailId + ", password=" + password + ", userRole=" + userRole + ", name=" + name
				+ ", dateOfBirth=" + dateOfBirth + ", gender=" + gender + ", phoneNumber=" + phoneNumber + ", address="
				+ address + ", avatar=" + avatar + ", status=" + status + ", registeredOn=" + registeredOn + "]";
	}
    
	
	
}
