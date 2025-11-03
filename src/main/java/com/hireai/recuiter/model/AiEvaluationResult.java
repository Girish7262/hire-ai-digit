package com.hireai.recuiter.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;

@Entity
public class AiEvaluationResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Application application;

    private double matchScore;
    private double skillsMatch;
    private double experienceMatch;
    private double educationMatch;

    @Lob
    private String summary;

    private LocalDateTime createdAt = LocalDateTime.now();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Application getApplication() {
		return application;
	}

	public void setApplication(Application application) {
		this.application = application;
	}

	public double getMatchScore() {
		return matchScore;
	}

	public void setMatchScore(double matchScore) {
		this.matchScore = matchScore;
	}

	public double getSkillsMatch() {
		return skillsMatch;
	}

	public void setSkillsMatch(double skillsMatch) {
		this.skillsMatch = skillsMatch;
	}

	public double getExperienceMatch() {
		return experienceMatch;
	}

	public void setExperienceMatch(double experienceMatch) {
		this.experienceMatch = experienceMatch;
	}

	public double getEducationMatch() {
		return educationMatch;
	}

	public void setEducationMatch(double educationMatch) {
		this.educationMatch = educationMatch;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public AiEvaluationResult(Long id, Application application, double matchScore, double skillsMatch,
			double experienceMatch, double educationMatch, String summary, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.application = application;
		this.matchScore = matchScore;
		this.skillsMatch = skillsMatch;
		this.experienceMatch = experienceMatch;
		this.educationMatch = educationMatch;
		this.summary = summary;
		this.createdAt = createdAt;
	}

	public AiEvaluationResult() {
		super();
	}

	@Override
	public String toString() {
		return "AiEvaluationResult [id=" + id + ", application=" + application + ", matchScore=" + matchScore
				+ ", skillsMatch=" + skillsMatch + ", experienceMatch=" + experienceMatch + ", educationMatch="
				+ educationMatch + ", summary=" + summary + ", createdAt=" + createdAt + "]";
	}
    
    
}
