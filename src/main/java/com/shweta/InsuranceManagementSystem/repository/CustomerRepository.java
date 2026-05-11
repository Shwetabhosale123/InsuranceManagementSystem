package com.shweta.InsuranceManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shweta.InsuranceManagementSystem.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {

	Customer findByEmail(String email);

	Customer findByEmailAndPassword(String email, String password);

}
