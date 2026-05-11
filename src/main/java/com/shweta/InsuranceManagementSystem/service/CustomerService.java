package com.shweta.InsuranceManagementSystem.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shweta.InsuranceManagementSystem.entities.Customer;
import com.shweta.InsuranceManagementSystem.repository.CustomerRepository;

@Service
public class CustomerService {
	@Autowired
	private CustomerRepository customerRepository;

	public String registerCustomer(Customer customer) {

		Customer existingCustomer = customerRepository.findByEmail(customer.getEmail());

		if (existingCustomer != null) {
			return "Email already registered";
		}

		customer.setCustomerId(UUID.randomUUID().toString());
		customerRepository.save(customer);

		return "Customer Registered Successfully";
	}

	public String loginCustomer(String email, String password) {

		Customer customer = customerRepository.findByEmailAndPassword(email, password);

		if (customer != null) {
			return "Login Successful";
		} else {
			return "Invalid Email or Password";
		}
	}
}