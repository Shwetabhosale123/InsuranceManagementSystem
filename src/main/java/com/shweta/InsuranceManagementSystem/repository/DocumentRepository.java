package com.shweta.InsuranceManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shweta.InsuranceManagementSystem.entities.Document;

public interface DocumentRepository extends JpaRepository<Document, String> {

}
