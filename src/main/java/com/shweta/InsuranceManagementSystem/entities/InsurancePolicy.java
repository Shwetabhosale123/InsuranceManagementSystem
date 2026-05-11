package com.shweta.InsuranceManagementSystem.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="insurance_policy")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsurancePolicy {

    @Id
    private String policyId;

    private String policyName;
    private String policyType;
    private double premiumAmount;
    private double coverageAmount;
    private int durationYears;
}
