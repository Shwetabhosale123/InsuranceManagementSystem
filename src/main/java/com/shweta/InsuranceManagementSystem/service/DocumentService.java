package com.shweta.InsuranceManagementSystem.service;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.shweta.InsuranceManagementSystem.entities.Claim;
import com.shweta.InsuranceManagementSystem.entities.Document;
import com.shweta.InsuranceManagementSystem.repository.ClaimRepository;
import com.shweta.InsuranceManagementSystem.repository.DocumentRepository;

@Service
public class DocumentService {

	@Value("${file.upload-dir}")
	private String uploadDir;

	@Autowired
	private DocumentRepository documentRepository;

	@Autowired
	private ClaimRepository claimRepository;

	public Document uploadDocument(String claimId, MultipartFile file) throws IOException {

		Claim claim = claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim Not Found"));

		File folder = new File(uploadDir);

		if (!folder.exists()) {
			folder.mkdirs();
		}

		String filePath = uploadDir + file.getOriginalFilename();

		file.transferTo(new File(filePath));

		Document document = new Document();

		document.setDocumentId(UUID.randomUUID().toString());

		document.setDocumentName(file.getOriginalFilename());

		document.setDocumentType(file.getContentType());

		document.setFilePath(filePath);

		document.setClaim(claim);

		return documentRepository.save(document);
	}
}
