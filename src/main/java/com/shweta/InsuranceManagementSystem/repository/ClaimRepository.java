package com.shweta.InsuranceManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shweta.InsuranceManagementSystem.entities.Claim;

public interface ClaimRepository extends JpaRepository<Claim, String> {

}
