package com.shweta.InsuranceManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shweta.InsuranceManagementSystem.entities.Claim;
import com.shweta.InsuranceManagementSystem.payload.ClaimRequest;
import com.shweta.InsuranceManagementSystem.service.ClaimService;

@RestController
@RequestMapping("/claim")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    @PostMapping("/raise")
    public Claim raiseClaim(
            @RequestBody ClaimRequest request)
    {
        return claimService.raiseClaim(request);
    }
    
    @GetMapping("/all")
    public List<Claim> getAllClaims()
    {
        return claimService.getAllClaims();
    }
    
    @PutMapping("/update-status/{claimId}")
    public Claim updateClaimStatus(
            @PathVariable String claimId,
            @RequestParam String status)
    {
        return claimService
                .updateClaimStatus(claimId, status);
    }
}
