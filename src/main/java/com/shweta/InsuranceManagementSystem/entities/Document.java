package com.shweta.InsuranceManagementSystem.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "documents")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Document {

    @Id
    private String documentId;

    private String documentName;

    private String documentType;

    private String filePath;

    @ManyToOne
    @JoinColumn(name = "claim_id")
    private Claim claim;
}
