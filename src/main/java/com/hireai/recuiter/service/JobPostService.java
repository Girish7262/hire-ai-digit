package com.hireai.recuiter.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hireai.recuiter.dto.AiGeneratedData;
import com.hireai.recuiter.dto.JobPostRequest;
import com.hireai.recuiter.model.JobPost;
import com.hireai.recuiter.repository.JobPostRepository;

@Service
public class JobPostService {

    @Autowired
    private JobPostRepository repo;

    @Autowired
    private AiJobGeneratorService aiService;

    public JobPost createJob(JobPostRequest request) {
        // 1. Generate content using AI
        AiGeneratedData aiData = aiService.generate(request);

        // 2. Save to DB
        JobPost job = new JobPost();
        job.setTitle(request.getTitle());
        job.setLocation(request.getLocation());
        job.setExperience(request.getExperience());
        job.setShortNote(request.getShortNote());

        // AI-generated fields
        job.setFullDescription(aiData.getDescription());
        job.setResponsibilities(aiData.getResponsibilities());
        job.setRequiredSkills(aiData.getSkills());
        job.setEducation(aiData.getEducation());
        job.setRole(aiData.getRole());
        job.setEmploymentType(aiData.getEmploymentType());
        job.setIndustryType(aiData.getIndustryType());
        job.setRoleCategory(aiData.getRoleCategory());

        // Static/hardcoded for now
        job.setRecruiterId(1L); // later replace with extracted recruiterId
        job.setCreatedAt(LocalDateTime.now());
        job.setUpdatedAt(LocalDateTime.now());

        return repo.save(job);
    }

    public List<JobPost> getRecruiterJobs(Long recruiterId) {
        return repo.findByRecruiterId(recruiterId);
    }
}
