package com.hireai.recuiter.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hireai.recuiter.dto.ApplicationResponseDTO;
import com.hireai.recuiter.service.ApplicationService;

@RestController
@RequestMapping("/api/recruiter")
public class RecruiterController {

    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/jobs/{jobId}/applications")
    public ResponseEntity<List<ApplicationResponseDTO>> getApplications(@PathVariable Long jobId) {
        List<ApplicationResponseDTO> apps = applicationService.getApplicationsForJob(jobId);
        return ResponseEntity.ok(apps);
    }
}

