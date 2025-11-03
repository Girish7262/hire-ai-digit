package com.hireai.recuiter.dto;

import java.time.LocalDateTime;

public class ApplicationResponseDTO {
	private String candidateName;
	private String email;
	private String resumeUrl;
	private String status;
	private double matchScore;
	private String summary;
	private LocalDateTime appliedAt;

	public String getCandidateName() {
		return candidateName;
	}

	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getResumeUrl() {
		return resumeUrl;
	}

	public void setResumeUrl(String resumeUrl) {
		this.resumeUrl = resumeUrl;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public double getMatchScore() {
		return matchScore;
	}

	public void setMatchScore(double matchScore) {
		this.matchScore = matchScore;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public LocalDateTime getAppliedAt() {
		return appliedAt;
	}

	public void setAppliedAt(LocalDateTime appliedAt) {
		this.appliedAt = appliedAt;
	}

	public ApplicationResponseDTO(String candidateName, String email, String resumeUrl, String status,
			double matchScore, String summary, LocalDateTime appliedAt) {
		super();
		this.candidateName = candidateName;
		this.email = email;
		this.resumeUrl = resumeUrl;
		this.status = status;
		this.matchScore = matchScore;
		this.summary = summary;
		this.appliedAt = appliedAt;
	}

	public ApplicationResponseDTO() {
		super();
	}

	@Override
	public String toString() {
		return "ApplicationResponseDTO [candidateName=" + candidateName + ", email=" + email + ", resumeUrl="
				+ resumeUrl + ", status=" + status + ", matchScore=" + matchScore + ", summary=" + summary
				+ ", appliedAt=" + appliedAt + "]";
	}

}
