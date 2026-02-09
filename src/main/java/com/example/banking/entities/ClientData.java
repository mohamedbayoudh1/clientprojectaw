package com.example.banking.entities;


import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class ClientData {

    // System-defined static defaults
    private final int officeId = 1;
    private final String dateFormat = "dd MMMM yyyy";
    private final String locale = "en";
    private final boolean active = true;
    private final int legalFormId = 1;

    // Dynamic variables
    private String firstname;
    private String lastname;
    private String externalId;
    private String emailAddress;
    private String mobileNo;
    private String dateOfBirth;
    private String faceToken;
    private String activationDate;
    private String submittedOnDate;
    private String password;
    private String confirmPassword;
    private List<Datatable> datatables;
    private Long fineractClientId;
    private int score;

    public void setOfficeId(int i) {
    }

    @Data
    public static class Datatable {
        private String registeredTableName;
        private Map<String, Object> data;
    }

    // Constructor enforcing default values
    public ClientData() {
        // Defaults set as final fields
    }
}
