package com.hireai.recuiter.model;

import java.time.LocalDateTime;

import com.hireai.recuiter.constant.ApplicationStatus;
//import com.hireai.recuiter.dto.UserDTO;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private JobPost jobPost;

//    @ManyToOne
//    private UserDTO candidate;

    @ManyToOne
    private Resume resume;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status = ApplicationStatus.PENDING;

    private LocalDateTime appliedAt = LocalDateTime.now();
    
    

	public Application() {
		super();
	}

	

//	public Application(Long id, JobPost jobPost, UserDTO candidate, Resume resume, ApplicationStatus status,
//			LocalDateTime appliedAt) {
//		super();
//		this.id = id;
//		this.jobPost = jobPost;
//		this.candidate = candidate;
//		this.resume = resume;
//		this.status = status;
//		this.appliedAt = appliedAt;
//	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public JobPost getJobPost() {
		return jobPost;
	}

	public void setJobPost(JobPost jobPost) {
		this.jobPost = jobPost;
	}

	public Resume getResume() {
		return resume;
	}

	public void setResume(Resume resume) {
		this.resume = resume;
	}

	public ApplicationStatus getStatus() {
		return status;
	}

	public void setStatus(ApplicationStatus status) {
		this.status = status;
	}

	public LocalDateTime getAppliedAt() {
		return appliedAt;
	}

	public void setAppliedAt(LocalDateTime appliedAt) {
		this.appliedAt = appliedAt;
	}

	
//	public UserDTO getCandidate() {
//		return candidate;
//	}
//
//	public void setCandidate(UserDTO candidate) {
//		this.candidate = candidate;
//	}

	@Override
	public String toString() {
		return "Application [id=" + id + ", jobPost=" + jobPost + ", resume=" + resume
				+ ", status=" + status + ", appliedAt=" + appliedAt + "]";
	}
    
}
