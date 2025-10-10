package com.cts.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class Users {
    @Id
    @Column(name = "email_id", nullable = false)
    private String emailId;

    

    

    // Getters and setters
    public String getEmailId() { return emailId; }
    public void setEmailId(String emailId) { this.emailId = emailId; }

    
	@Override
	public String toString() {
		return "Users [emailId=" + emailId + "]";
	}

}


