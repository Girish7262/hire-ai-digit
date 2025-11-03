package com.hireai.recuiter.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
public class JobPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String location;
    private String experience;

    @Column(length = 1000)
    private String shortNote; // Recruiter's raw input

    @Column(length = 5000)
    private String fullDescription; // AI generated

    @Column(length = 3000)
    private String responsibilities;

    @Column(length = 2000)
    private String requiredSkills;

    private String education;
    private String role;
    private String employmentType;
    private String industryType;
    private String roleCategory;

    private Long recruiterId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // --- Constructors ---
    public JobPost() {}

    public JobPost(Long id, String title, String location, String experience, String shortNote,
                   String fullDescription, String responsibilities, String requiredSkills,
                   String education, String role, String employmentType,
                   String industryType, String roleCategory,
                   Long recruiterId, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.experience = experience;
        this.shortNote = shortNote;
        this.fullDescription = fullDescription;
        this.responsibilities = responsibilities;
        this.requiredSkills = requiredSkills;
        this.education = education;
        this.role = role;
        this.employmentType = employmentType;
        this.industryType = industryType;
        this.roleCategory = roleCategory;
        this.recruiterId = recruiterId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // --- Getters & Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getShortNote() { return shortNote; }
    public void setShortNote(String shortNote) { this.shortNote = shortNote; }

    public String getFullDescription() { return fullDescription; }
    public void setFullDescription(String fullDescription) { this.fullDescription = fullDescription; }

    public String getResponsibilities() { return responsibilities; }
    public void setResponsibilities(String responsibilities) { this.responsibilities = responsibilities; }

    public String getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(String requiredSkills) { this.requiredSkills = requiredSkills; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }

    public String getIndustryType() { return industryType; }
    public void setIndustryType(String industryType) { this.industryType = industryType; }

    public String getRoleCategory() { return roleCategory; }
    public void setRoleCategory(String roleCategory) { this.roleCategory = roleCategory; }

    public Long getRecruiterId() { return recruiterId; }
    public void setRecruiterId(Long recruiterId) { this.recruiterId = recruiterId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "JobPost{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", location='" + location + '\'' +
                ", experience='" + experience + '\'' +
                ", shortNote='" + shortNote + '\'' +
                ", fullDescription='" + fullDescription + '\'' +
                ", responsibilities='" + responsibilities + '\'' +
                ", requiredSkills='" + requiredSkills + '\'' +
                ", education='" + education + '\'' +
                ", role='" + role + '\'' +
                ", employmentType='" + employmentType + '\'' +
                ", industryType='" + industryType + '\'' +
                ", roleCategory='" + roleCategory + '\'' +
                ", recruiterId=" + recruiterId +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
