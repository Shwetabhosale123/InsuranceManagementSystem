package com.shweta.InsuranceManagementSystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PremiumResponse {

    private String policyType;

    private Double coverageAmount;

    private Double premiumAmount;
}
