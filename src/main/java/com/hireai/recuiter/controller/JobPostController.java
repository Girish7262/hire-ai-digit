package com.hireai.recuiter.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hireai.recuiter.dto.JobPostRequest;
import com.hireai.recuiter.dto.JobPostResponse;
import com.hireai.recuiter.model.JobPost;
import com.hireai.recuiter.service.JobPostService;

@RestController
@RequestMapping("/api/recruiter/job")
public class JobPostController {

    @Autowired
    private JobPostService jobService;

    // 🔹 API to create new job using AI-generated description
    @PostMapping("/create")
    public ResponseEntity<JobPostResponse> createJob(@RequestBody JobPostRequest request) {
//    	@RequestHeader("Authorization") String token
        // TODO: Replace with real recruiterId from JWT token
        // Long recruiterId = JwtUtil.extractUserId(token);
        Long recruiterId = 1L; // ✅ Hardcoded for dev/test

        JobPost job = jobService.createJob(request); // or pass recruiterId in future

        JobPostResponse response = new JobPostResponse(
        	    job.getId(),
        	    job.getTitle(),
        	    job.getFullDescription(),
        	    job.getResponsibilities(),
        	    job.getRequiredSkills(),
        	    job.getLocation(),
        	    job.getExperience(),
        	    job.getEducation(),
        	    job.getRole(),
        	    job.getEmploymentType(),
        	    job.getIndustryType(),
        	    job.getRoleCategory(),
        	    job.getCreatedAt()
        	);


        return ResponseEntity.ok(response);
    }

    // 🔹 API to get all jobs created by recruiter
    @GetMapping("/my-jobs")
    public ResponseEntity<List<JobPost>> getJobs(@RequestHeader("Authorization") String token) {

        // TODO: Replace with real recruiterId from JWT token
        // Long recruiterId = JwtUtil.extractUserId(token);
        Long recruiterId = 1L; // ✅ Hardcoded for dev/test

        List<JobPost> jobs = jobService.getRecruiterJobs(recruiterId);
        return ResponseEntity.ok(jobs);
    }
}
