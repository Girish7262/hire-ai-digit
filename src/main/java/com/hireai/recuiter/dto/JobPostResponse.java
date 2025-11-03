package com.hireai.recuiter.dto;

import java.time.LocalDateTime;

public class JobPostResponse {

    private Long id;
    private String title;
    private String fullDescription;
    private String responsibilities;
    private String requiredSkills;
    private String location;
    private String experience;
    private String education;
    private String role;
    private String employmentType;
    private String industryType;
    private String roleCategory;
    private LocalDateTime createdAt;

    public JobPostResponse() {}

    public JobPostResponse(Long id, String title, String fullDescription, String responsibilities, String requiredSkills,
                           String location, String experience, String education, String role,
                           String employmentType, String industryType, String roleCategory,
                           LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.fullDescription = fullDescription;
        this.responsibilities = responsibilities;
        this.requiredSkills = requiredSkills;
        this.location = location;
        this.experience = experience;
        this.education = education;
        this.role = role;
        this.employmentType = employmentType;
        this.industryType = industryType;
        this.roleCategory = roleCategory;
        this.createdAt = createdAt;
    }

    // Getters and Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getFullDescription() { return fullDescription; }
    public void setFullDescription(String fullDescription) { this.fullDescription = fullDescription; }

    public String getResponsibilities() { return responsibilities; }
    public void setResponsibilities(String responsibilities) { this.responsibilities = responsibilities; }

    public String getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(String requiredSkills) { this.requiredSkills = requiredSkills; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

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

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "JobPostResponse{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", fullDescription='" + fullDescription + '\'' +
                ", responsibilities='" + responsibilities + '\'' +
                ", requiredSkills='" + requiredSkills + '\'' +
                ", location='" + location + '\'' +
                ", experience='" + experience + '\'' +
                ", education='" + education + '\'' +
                ", role='" + role + '\'' +
                ", employmentType='" + employmentType + '\'' +
                ", industryType='" + industryType + '\'' +
                ", roleCategory='" + roleCategory + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
