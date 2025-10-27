package com.cts.dto;

public class TokenValidationResponse {
    private boolean valid;
    private String emailId;
    private Role userRole;

    public TokenValidationResponse() {}

    public TokenValidationResponse(boolean valid, String emailId, Role userRole) {
        this.valid = valid;
        this.emailId = emailId;
        this.userRole = userRole;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public Role getUserRole() {
        return userRole;
    }

    public void setUserRole(Role userRole) {
        this.userRole = userRole;
    }
}
