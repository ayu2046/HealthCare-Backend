package com.cts.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class FeedbackDTO {

//	@NotBlank(message="doctor id is required")
    private int  doctorid;
//	@NotBlank(message="patient id is required")
    private  int patientid;
    @NotBlank(message="Note should not be blank")
	@Size(min=10,message="Please specify feedback minimum 10 characters")
    private String notes;
    
	@Min( value=1 , message="Rating between 1 and 10")
	@Max(value=10 , message="Rating between 1 and 10")
	private int rating;
	public int getDoctorid() {
		return doctorid;
	}
	public void setDoctorid(int doctorid) {
		this.doctorid = doctorid;
	}
	public int getPatientid() {
		return patientid;
	}
	public void setPatientid(int patientid) {
		this.patientid = patientid;
	}
	public String getNotes() {
		return notes;
	}
	public void setNotes(String notes) {
		this.notes = notes;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}

    // Getters and Setters
    
 
}