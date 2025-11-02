package com.cts.dto;

import java.time.LocalDate;

public class DoctorUnavailabilityRequestDTO {
    private LocalDate date;
    private String reason;

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
