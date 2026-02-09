package com.example.banking.DTO;



import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class LoanDemandStatusDTO {
    private Long loanDemandId;
    private String loanPurpose;
    private Double loanAmount;
    private String status;
    private String businessName;
    private String businessType;
    private String submissionDate;

}

