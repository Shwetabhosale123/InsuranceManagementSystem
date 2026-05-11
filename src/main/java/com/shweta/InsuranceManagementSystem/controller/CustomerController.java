package com.shweta.InsuranceManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shweta.InsuranceManagementSystem.dto.LoginRequest;
import com.shweta.InsuranceManagementSystem.entities.Customer;
import com.shweta.InsuranceManagementSystem.service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {
	@Autowired
	private CustomerService customerService;

	@PostMapping("/register")
	public String registerCustomer(@RequestBody Customer customer) {
		return customerService.registerCustomer(customer);
	}

	@PostMapping("/login")
	public String loginCustomer(@RequestBody LoginRequest loginRequest) {
	    return customerService.loginCustomer(loginRequest.getEmail(), loginRequest.getPassword());
	}
	
	
}