package com.shweta.InsuranceManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shweta.InsuranceManagementSystem.entities.Claim;
import com.shweta.InsuranceManagementSystem.entities.PurchasedPolicy;
import com.shweta.InsuranceManagementSystem.payload.ClaimRequest;
import com.shweta.InsuranceManagementSystem.repository.ClaimRepository;
import com.shweta.InsuranceManagementSystem.repository.PurchasedPolicyRepository;

@Service
public class ClaimService {

	@Autowired
	private ClaimRepository claimRepository;

	@Autowired
	private PurchasedPolicyRepository purchasedPolicyRepository;

	public Claim raiseClaim(ClaimRequest request) {

		PurchasedPolicy purchasedPolicy = purchasedPolicyRepository.findById(request.getPurchaseId())
				.orElseThrow(() -> new RuntimeException("Purchased Policy Not Found"));

		Claim claim = new Claim();

		claim.setClaimId(request.getClaimId());

		claim.setClaimAmount(request.getClaimAmount());

		claim.setClaimReason(request.getClaimReason());

		claim.setClaimStatus("PENDING");

		claim.setPurchasedPolicy(purchasedPolicy);

		return claimRepository.save(claim);
	}
	
	public List<Claim> getAllClaims()
	{
	    return claimRepository.findAll();
	}
	
	public Claim updateClaimStatus(
	        String claimId,
	        String status)
	{

	    Claim claim = claimRepository.findById(claimId)
	            .orElseThrow(() ->
	            new RuntimeException("Claim Not Found"));

	    claim.setClaimStatus(status);

	    return claimRepository.save(claim);
	}
}
