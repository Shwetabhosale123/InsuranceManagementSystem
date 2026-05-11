package com.shweta.InsuranceManagementSystem.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "claim_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Claim {

    @Id
    private String claimId;

    private Double claimAmount;

    private String claimReason;

    private String claimStatus;

    @ManyToOne
    @JoinColumn(name = "purchase_id")
    private PurchasedPolicy purchasedPolicy;
    
    @OneToMany(mappedBy = "claim")
    private List<Document> documents;
}
