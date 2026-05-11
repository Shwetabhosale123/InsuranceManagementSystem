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

import com.shweta.InsuranceManagementSystem.dto.PremiumResponse;
import com.shweta.InsuranceManagementSystem.entities.InsurancePolicy;
import com.shweta.InsuranceManagementSystem.service.PolicyService;

@RestController
@RequestMapping("/policy")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    @PostMapping("/add")
    public String addPolicy(@RequestBody InsurancePolicy policy) {
        return policyService.addPolicy(policy);
    }
    
    @GetMapping("/all")
    public List<InsurancePolicy> getAllPolicies() {
        return policyService.getAllPolicies();
    }	
    @GetMapping("/calculatePremium/{policyType}/{coverageAmount}")
    public ResponseEntity<PremiumResponse> calculatePremium(
            @PathVariable String policyType,
            @PathVariable Double coverageAmount)
    {
        return ResponseEntity.ok(
                policyService.calculatePremium(
                        policyType,
                        coverageAmount));
    }
}
