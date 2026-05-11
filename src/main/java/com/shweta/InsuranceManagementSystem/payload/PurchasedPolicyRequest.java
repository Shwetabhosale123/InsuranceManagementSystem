package com.shweta.InsuranceManagementSystem.payload;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PurchasedPolicyRequest {

    private String purchaseId;

    private String customerId;

    private String policyId;
}
