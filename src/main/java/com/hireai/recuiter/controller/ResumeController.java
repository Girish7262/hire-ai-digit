package com.hireai.recuiter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hireai.recuiter.security.JwtValidator;
import com.hireai.recuiter.service.ResumeService;

@RestController
@RequestMapping("/api/candidate/resumes")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;
    
    @Autowired
    JwtValidator jwtValidator;

//    @PostMapping("/upload")
//    public ResponseEntity<Resume> uploadResume(@RequestParam("file") MultipartFile file,Principal principal) throws IOException {
//    	UserDTO candidate = jwtValidator.getUserFromPrincipal(principal);
//        Resume resume = resumeService.uploadResume(file, candidate);
//        return ResponseEntity.ok(resume);
//    }
}
