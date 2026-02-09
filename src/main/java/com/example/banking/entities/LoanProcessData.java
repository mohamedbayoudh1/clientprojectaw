package com.example.banking.entities;

import com.example.banking.DTO.LoanRepaymentRequest;
import lombok.Data;

@Data
public class LoanProcessData {

        private LoanData affectData;
        private ApproveLoan approveData;
        private LoanDisburse disburseData;

        // Optional fields for repayment calculation
        private Integer productId;
        private Double principal;
        private Integer loanTermFrequency;
        private Integer numberOfRepayments;
        private Double interestRatePerPeriod;
        private Integer clientId;

        // Helper method to populate repayment request
        public LoanRepaymentRequest toRepaymentRequest() {
                LoanRepaymentRequest request = new LoanRepaymentRequest();

                // Map only the required fields
                request.setProductId(this.productId);
                request.setPrincipal(String.valueOf(this.principal)); // Ensure principal is converted to String
                request.setLoanTermFrequency(this.loanTermFrequency);
                request.setNumberOfRepayments(this.numberOfRepayments);
                request.setInterestRatePerPeriod(this.interestRatePerPeriod);
                request.setClientId(this.clientId);

                // Refresh dates to ensure the required fields are populated
                request.refreshDates();

                return request;
        }
    }
