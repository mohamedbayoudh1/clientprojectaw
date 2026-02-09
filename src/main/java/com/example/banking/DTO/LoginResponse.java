package com.example.banking.DTO;

public class LoginResponse {
    private String token;
    private String userType; // "ADMIN" or "CLIENT"
    private String dashboardUrl;
    private Long id;         // Ensure this is a Long type
    private String firstName;
    private String lastName;
    private String message;

    // Constructor for successful responses
    public LoginResponse(String token, String userType, String dashboardUrl, Long id, String firstName, String lastName) {
        this.token = token;
        this.userType = userType;
        this.dashboardUrl = dashboardUrl;
        this.id = id;  // No need to convert, already Long
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Constructor for error responses
    public LoginResponse(String token, String userType, String dashboardUrl, Long id, String firstName, String lastName, String message) {
        this.token = token;
        this.userType = userType;
        this.dashboardUrl = dashboardUrl;
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.message = message;
    }

    // Getters and setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getDashboardUrl() {
        return dashboardUrl;
    }

    public void setDashboardUrl(String dashboardUrl) {
        this.dashboardUrl = dashboardUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
