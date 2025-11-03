package com.hireai.recuiter.dto;


public class AiGeneratedData {

    private String description;
    private String responsibilities;
    private String skills;
    private String education;
    private String role;
    private String employmentType;
    private String industryType;
    private String roleCategory;
    

    public AiGeneratedData() {}

    public AiGeneratedData(String description, String responsibilities, String skills, String education, String role,
                           String industryType, String employmentType, String roleCategory) {
        this.description = description;
        this.responsibilities = responsibilities;
        this.skills = skills;
        this.education = education;
        this.role = role;
        this.industryType = industryType;
        this.employmentType = employmentType;
        this.roleCategory = roleCategory;
    }

    // Getters & Setters
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResponsibilities() {
        return responsibilities;
    }

    public void setResponsibilities(String responsibilities) {
        this.responsibilities = responsibilities;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public String getIndustryType() {
        return industryType;
    }

    public void setIndustryType(String industryType) {
        this.industryType = industryType;
    }

    public String getRoleCategory() {
        return roleCategory;
    }

    public void setRoleCategory(String roleCategory) {
        this.roleCategory = roleCategory;
    }
}


