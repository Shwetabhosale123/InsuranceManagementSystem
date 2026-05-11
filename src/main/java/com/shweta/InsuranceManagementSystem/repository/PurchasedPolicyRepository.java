package com.shweta.InsuranceManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shweta.InsuranceManagementSystem.entities.PurchasedPolicy;

public interface PurchasedPolicyRepository extends JpaRepository<PurchasedPolicy, String>{

	List<PurchasedPolicy> findByCustomerCustomerId(String customerId);

	PurchasedPolicy findByCustomerCustomerIdAndPolicyPolicyId(String customerId, String policyId);
	
	List<PurchasedPolicy> findAll();
}
