package com.shweta.InsuranceManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shweta.InsuranceManagementSystem.dto.CustomerPolicyResponse;
import com.shweta.InsuranceManagementSystem.entities.PurchasedPolicy;
import com.shweta.InsuranceManagementSystem.payload.PurchasedPolicyRequest;
import com.shweta.InsuranceManagementSystem.service.PurchasedPolicyService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/purchase")
public class PurchasedPolicyController {

    @Autowired
    private PurchasedPolicyService purchasedPolicyService;

    @PostMapping("/buy")
    public PurchasedPolicy buyPolicy(@RequestBody PurchasedPolicyRequest request)
    {
        return purchasedPolicyService.buyPolicy(request);
    }
    
    @GetMapping("/customer/{customerId}")
    public List<PurchasedPolicy> getPurchasedPoliciesByCustomer(@PathVariable String customerId) {
        return purchasedPolicyService.getPurchasedPoliciesByCustomer(customerId);
    }
    
    @GetMapping("/dashboard/{customerId}")
    public List<CustomerPolicyResponse> getCustomerPolicyDashboard(@PathVariable String customerId) {
        return purchasedPolicyService.getCustomerPolicyDashboard(customerId);
    }
    @GetMapping("/all")
    public ResponseEntity<List<PurchasedPolicy>> getAllPolicies()
    {
        return ResponseEntity.ok(
                purchasedPolicyService.getAllPurchasedPolicies());
    }
    
    @PutMapping("/update-status/{purchaseId}")
    public PurchasedPolicy updatePremiumStatus(
            @PathVariable String purchaseId,
            @RequestParam String status)
    {
        return purchasedPolicyService
                .updatePremiumStatus(purchaseId, status);
    }
    
    
}
