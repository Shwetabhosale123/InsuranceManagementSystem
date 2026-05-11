package com.shweta.InsuranceManagementSystem.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shweta.InsuranceManagementSystem.dto.PremiumResponse;
import com.shweta.InsuranceManagementSystem.entities.InsurancePolicy;
import com.shweta.InsuranceManagementSystem.repository.PolicyRepository;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    public String addPolicy(InsurancePolicy policy) {

        policy.setPolicyId(UUID.randomUUID().toString());
        policyRepository.save(policy);

        return "Insurance Policy Added Successfully";
    }
    
    public List<InsurancePolicy> getAllPolicies() {
        return policyRepository.findAll();
    }
    
    public PremiumResponse calculatePremium(
            String policyType,
            Double coverageAmount)
    {
        double rate = 0;

        if(policyType.equalsIgnoreCase("Health"))
        {
            rate = 0.05;
        }
        else if(policyType.equalsIgnoreCase("Vehicle"))
        {
            rate = 0.07;
        }
        else if(policyType.equalsIgnoreCase("Life"))
        {
            rate = 0.10;
        }
        else
        {
            throw new RuntimeException("Invalid Policy Type");
        }

        double premium = coverageAmount * rate;

        return new PremiumResponse(
                policyType,
                coverageAmount,
                premium);
    }
}