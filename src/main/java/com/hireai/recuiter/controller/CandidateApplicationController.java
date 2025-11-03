package com.hireai.recuiter.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hireai.recuiter.model.Application;
import com.hireai.recuiter.security.JwtValidator;
import com.hireai.recuiter.service.ApplicationService;

@RestController
@RequestMapping("/api/candidate/applications")
public class CandidateApplicationController {

    @Autowired
    private ApplicationService applicationService;
    
    @Autowired
    private JwtValidator jwtValidator;

    @PostMapping("/apply")
    public ResponseEntity<Application> applyToJob(@RequestParam Long jobId,@RequestParam Long resumeId,Principal principal) {
//        UserDTO candidate = jwtValidator.getUserFromPrincipal(principal);
//        Application app = applicationService.applyToJob(jobId, resumeId, candidate);
        return (ResponseEntity<Application>) ResponseEntity.ok();
    }
}
