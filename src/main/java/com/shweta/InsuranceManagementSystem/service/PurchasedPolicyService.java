package com.shweta.InsuranceManagementSystem.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shweta.InsuranceManagementSystem.dto.CustomerPolicyResponse;
import com.shweta.InsuranceManagementSystem.entities.Customer;
import com.shweta.InsuranceManagementSystem.entities.InsurancePolicy;
import com.shweta.InsuranceManagementSystem.entities.PurchasedPolicy;
import com.shweta.InsuranceManagementSystem.exception.ResourceNotFoundException;
import com.shweta.InsuranceManagementSystem.payload.PurchasedPolicyRequest;
import com.shweta.InsuranceManagementSystem.repository.CustomerRepository;
import com.shweta.InsuranceManagementSystem.repository.PolicyRepository;
import com.shweta.InsuranceManagementSystem.repository.PurchasedPolicyRepository;

@Service
public class PurchasedPolicyService {

	@Autowired
	private PurchasedPolicyRepository purchasedPolicyRepository;

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private PolicyRepository policyRepository;

	public PurchasedPolicy buyPolicy(PurchasedPolicyRequest request) {
		Customer customer = customerRepository.findById(request.getCustomerId())
				.orElseThrow(() -> new RuntimeException("Customer Not Found"));

		InsurancePolicy policy = policyRepository.findById(request.getPolicyId())
				.orElseThrow(() -> new RuntimeException("Policy Not Found"));

		PurchasedPolicy purchasedPolicy = new PurchasedPolicy();

		purchasedPolicy.setPurchaseId(request.getPurchaseId());

		purchasedPolicy.setCustomer(customer);

		purchasedPolicy.setPolicy(policy);
		
		purchasedPolicy.setPurchaseDate(LocalDate.now());

	    purchasedPolicy.setPremiumPaidStatus("PAID");

		return purchasedPolicyRepository.save(purchasedPolicy);
	}

	public List<PurchasedPolicy> getPurchasedPoliciesByCustomer(String customerId) {
		return purchasedPolicyRepository.findByCustomerCustomerId(customerId);
	}
	
	public List<PurchasedPolicy> getAllPurchasedPolicies() {
		return purchasedPolicyRepository.findAll();
	}

	public List<CustomerPolicyResponse> getCustomerPolicyDashboard(String customerId) {

		List<PurchasedPolicy> purchasedPolicies = purchasedPolicyRepository.findByCustomerCustomerId(customerId);

		List<CustomerPolicyResponse> responseList = new ArrayList<>();

		for (PurchasedPolicy purchase : purchasedPolicies) {

			Optional<InsurancePolicy> policyOptional = policyRepository.findById(purchase.getPolicy().getPolicyId());

			if (policyOptional.isPresent()) {

				InsurancePolicy policy = policyOptional.get();

				CustomerPolicyResponse response = new CustomerPolicyResponse();

				response.setPurchaseId(purchase.getPurchaseId());
				response.setPurchaseDate(purchase.getPurchaseDate());
				response.setPremiumPaidStatus(purchase.getPremiumPaidStatus());

				response.setPolicyName(policy.getPolicyName());
				response.setPolicyType(policy.getPolicyType());
				response.setPremiumAmount(policy.getPremiumAmount());
				response.setCoverageAmount(policy.getCoverageAmount());
				response.setDurationYears(policy.getDurationYears());

				responseList.add(response);
			}
		}

		return responseList;
	}
	
	public PurchasedPolicy updatePremiumStatus(
	        String purchaseId,
	        String status)
	{

	    PurchasedPolicy purchasedPolicy =
	            purchasedPolicyRepository.findById(purchaseId)
	            .orElseThrow(() ->
	            new RuntimeException("Purchased Policy Not Found"));

	    purchasedPolicy.setPremiumPaidStatus(status);

	    return purchasedPolicyRepository.save(purchasedPolicy);
	}

	
	
	
}