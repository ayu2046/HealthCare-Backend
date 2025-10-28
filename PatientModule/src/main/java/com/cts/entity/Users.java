package com.cts.entity;
 
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
 
@Entity
@Table(name="users")
public class Users {
	@Id
	@Column(name="email_id",nullable = false)
private String emailId;
private String password;
private String name;
private String dateOfBirth;
private String gender;
private String phoneNumber;
private String address;
private String avatar;
private boolean status;
@Column(name="user_type")
private String userType;
public String getUserType() {
	return userType;
}
public void setUserType(String userType) {
	this.userType = userType;
}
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
@Override
public String toString() {
	return "Users [emailId=" + emailId + ", password=" + password + ", name=" + name + ", dateOfBirth=" + dateOfBirth
			+ ", gender=" + gender + ", phoneNumber=" + phoneNumber + ", address=" + address + ", avatar=" + avatar
			+ ", status=" + status + ", userType=" + userType + "]";
}
 
}
 
