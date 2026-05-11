package com.shweta.InsuranceManagementSystem.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name="purchased_policy")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PurchasedPolicy {

    @Id
    private String purchaseId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "policy_id")
    private InsurancePolicy policy;
    
    private LocalDate purchaseDate;
      
    private String premiumPaidStatus;
    
}
