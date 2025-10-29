package com.cts.entity;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PATIENT")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bloodType;
    private String emergencyContact;
    private String medicalHistory;
    private String allergies;
    private String homeAddress;

    @OneToOne
    @JoinColumn(name = "email_id", referencedColumnName = "email_id")
    private Users user;

    public Patient(Long id, String bloodType, String emergencyContact, String medicalHistory, String allergies,
			String homeAddress, Users user) {
		super();
		this.id = id;
		this.bloodType = bloodType;
		this.emergencyContact = emergencyContact;
		this.medicalHistory = medicalHistory;
		this.allergies = allergies;
		this.homeAddress = homeAddress;
		this.user = user;
	}
	// Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }

    public String getMedicalHistory() { return medicalHistory; }
    public void setMedicalHistory(String medicalHistory) { this.medicalHistory = medicalHistory; }

    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }

    public String getHomeAddress() { return homeAddress; }
    public void setHomeAddress(String homeAddress) { this.homeAddress = homeAddress; }

    public Users getUser() { return user; }
    public void setUser(Users user) { this.user = user; }
	@Override
	public String toString() {
		return "Patient [id=" + id + ", bloodType=" + bloodType + ", emergencyContact=" + emergencyContact
				+ ", medicalHistory=" + medicalHistory + ", allergies=" + allergies + ", homeAddress=" + homeAddress
				+ ", user=" + user + "]";
	}
	public Patient() {
	    // Required by JPA
	}
}
