package com.shweta.InsuranceManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shweta.InsuranceManagementSystem.entities.InsurancePolicy;

public interface PolicyRepository extends JpaRepository<InsurancePolicy, String> {

}
