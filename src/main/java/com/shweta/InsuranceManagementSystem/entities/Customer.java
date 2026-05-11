package com.shweta.InsuranceManagementSystem.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="customer_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

	@Id
	private String customerId;
    private String customerName;
    private String email;
    private String mobile;
    private String password;
    private String address;
}
