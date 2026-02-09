package com.example.banking.DTO;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class LoanrepayPeriodDTO {

        private int id;
        private String accountNo;
        private Status status;
        private int clientId;
        private String clientAccountNo;
        private String clientName;
        private int clientOfficeId;
        private int loanProductId;
        private String loanProductName;
        private String loanProductDescription;
        private boolean isLoanProductLinkedToFloatingRate;
        private LoanType loanType;
        private Currency currency;
        private double principal;
        private double approvedPrincipal;
        private double proposedPrincipal;
        private double netDisbursalAmount;
        private int termFrequency;
        private TermPeriodFrequencyType termPeriodFrequencyType;
        private int numberOfRepayments;
        private int repaymentEvery;
        private RepaymentFrequencyType repaymentFrequencyType;
        private double interestRatePerPeriod;
        private InterestRateFrequencyType interestRateFrequencyType;
        private double annualInterestRate;
        private boolean isFloatingInterestRate;
        private AmortizationType amortizationType;
        private InterestType interestType;
        private InterestCalculationPeriodType interestCalculationPeriodType;
        private boolean allowPartialPeriodInterestCalculation;
        private String transactionProcessingStrategyCode;
        private String transactionProcessingStrategyName;
        private boolean syncDisbursementWithMeeting;
        private boolean disallowExpectedDisbursements;
        private Timeline timeline;
        private Summary summary;
        private RepaymentSchedule repaymentSchedule;
@Getter
@Setter
        public static class Status {
            private int id;
            private String code;
            private String value;
            private boolean pendingApproval;
            private boolean waitingForDisbursal;
            private boolean active;
            private boolean closedObligationsMet;
            private boolean closedWrittenOff;
            private boolean closedRescheduled;
            private boolean closed;
            private boolean overpaid;
        }
    @Getter
    @Setter
        public static class LoanType {
            private int id;
            private String code;
            private String value;
        }
    @Getter
    @Setter
        public static class Currency {
            private String code;
            private String name;
            private int decimalPlaces;
            private int inMultiplesOf;
            private String displaySymbol;
            private String nameCode;
            private String displayLabel;
        }
    @Getter
    @Setter
        public static class TermPeriodFrequencyType {
            private int id;
            private String code;
            private String value;
        }
    @Getter
    @Setter
        public static class RepaymentFrequencyType {
            private int id;
            private String code;
            private String value;
        }
    @Getter
    @Setter
        public static class InterestRateFrequencyType {
            private int id;
            private String code;
            private String value;
        }
    @Getter
    @Setter
        public static class AmortizationType {
            private int id;
            private String code;
            private String value;
        }
    @Getter
    @Setter
        public static class InterestType {
            private int id;
            private String code;
            private String value;
        }
    @Getter
    @Setter
        public static class InterestCalculationPeriodType {
            private int id;
            private String code;
            private String value;
        }
    @Getter
    @Setter
        public static class Timeline {
            private List<Integer> submittedOnDate;
            private String submittedByUsername;
            private String submittedByFirstname;
            private String submittedByLastname;
            private List<Integer> approvedOnDate;
            private String approvedByUsername;
            private String approvedByFirstname;
            private String approvedByLastname;
            private List<Integer> expectedDisbursementDate;
            private List<Integer> actualDisbursementDate;
            private String disbursedByUsername;
            private String disbursedByFirstname;
            private String disbursedByLastname;
            private List<Integer> actualMaturityDate;
            private List<Integer> expectedMaturityDate;
        }
    @Getter
    @Setter
        public static class Summary {
            private Currency currency;
            private double principalDisbursed;
            private double principalAdjustments;
            private double principalPaid;
            private double principalWrittenOff;
            private double principalOutstanding;
            private double principalOverdue;
            private double interestCharged;
            private double interestPaid;
            private double interestWaived;
            private double interestWrittenOff;
            private double interestOutstanding;
            private double interestOverdue;
            private double totalExpectedRepayment;
            private double totalRepayment;
            private double totalExpectedCostOfLoan;
            private double totalCostOfLoan;
            private double totalWaived;
            private double totalWrittenOff;
            private double totalOutstanding;
            private double totalOverdue;
            private double totalRecovered;
            private List<Integer> overdueSinceDate;
        }
    @Getter
    @Setter
        public static class RepaymentSchedule {
            private Currency currency;
            private int loanTermInDays;
            private double totalPrincipalDisbursed;
            private double totalPrincipalExpected;
            private double totalPrincipalPaid;
            private double totalInterestCharged;
            private double totalFeeChargesCharged;
            private double totalPenaltyChargesCharged;
            private double totalWaived;
            private double totalWrittenOff;
            private double totalRepaymentExpected;
            private double totalRepayment;
            private double totalPaidInAdvance;
            private double totalPaidLate;
            private double totalOutstanding;
            private double totalCredits;
            private List<Period> periods;
        @Getter
        @Setter
            public static class Period {
                private int period;
                private List<Integer> fromDate;
                private List<Integer> dueDate;
                private boolean complete;
                private int daysInPeriod;
                private double principalOriginalDue;
                private double principalDue;
                private double principalPaid;
                private double interestOriginalDue;
                private double interestDue;
                private double interestPaid;
                private double totalOriginalDueForPeriod;
                private double totalDueForPeriod;
                private double totalPaidForPeriod;
            }
        }
    }

