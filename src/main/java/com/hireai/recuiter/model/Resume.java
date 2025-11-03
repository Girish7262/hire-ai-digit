package com.hireai.recuiter.model;

import java.time.LocalDateTime;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;

@Entity
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @ManyToOne
//    private UserDTO candidate;

    private String fileUrl;

    @Lob
    private String parsedText;

    private LocalDateTime uploadedAt = LocalDateTime.now();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

//	public UserDTO getCandidate() {
//		return candidate;
//	}
//
//	public void setCandidate(UserDTO candidate) {
//		this.candidate = candidate;
//	}

	public String getFileUrl() {
		return fileUrl;
	}

	public void setFileUrl(String fileUrl) {
		this.fileUrl = fileUrl;
	}

	public String getParsedText() {
		return parsedText;
	}

	public void setParsedText(String parsedText) {
		this.parsedText = parsedText;
	}

	public LocalDateTime getUploadedAt() {
		return uploadedAt;
	}

	public void setUploadedAt(LocalDateTime uploadedAt) {
		this.uploadedAt = uploadedAt;
	}

//	public Resume(Long id, UserDTO candidate, String fileUrl, String parsedText, LocalDateTime uploadedAt) {
//		super();
//		this.id = id;
//		this.candidate = candidate;
//		this.fileUrl = fileUrl;
//		this.parsedText = parsedText;
//		this.uploadedAt = uploadedAt;
//	}

	public Resume() {
		super();
	}

	@Override
	public String toString() {
		return "Resume [id=" + id + ", fileUrl=" + fileUrl + ", parsedText=" + parsedText + ", uploadedAt=" + uploadedAt
				+ "]";
	}
    
    
}
