package com.shweta.InsuranceManagementSystem.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClaimRequest {

    private String claimId;

    private Double claimAmount;

    private String claimReason;

    private String purchaseId;
}
