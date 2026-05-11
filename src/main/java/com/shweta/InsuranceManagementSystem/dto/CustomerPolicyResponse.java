package com.shweta.InsuranceManagementSystem.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerPolicyResponse {

    private String purchaseId;
    private LocalDate  purchaseDate;
    private String premiumPaidStatus;

    private String policyName;
    private String policyType;
    private double premiumAmount;
    private double coverageAmount;
    private int durationYears;
}
