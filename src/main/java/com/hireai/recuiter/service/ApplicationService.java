package com.hireai.recuiter.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hireai.recuiter.constant.ApplicationStatus;
import com.hireai.recuiter.dto.ApplicationResponseDTO;
import com.hireai.recuiter.model.Application;
import com.hireai.recuiter.model.JobPost;
import com.hireai.recuiter.model.Resume;
import com.hireai.recuiter.repository.AiEvaluationResultRepository;
import com.hireai.recuiter.repository.ApplicationRepository;
import com.hireai.recuiter.repository.JobPostRepository;
import com.hireai.recuiter.repository.ResumeRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private AiEvaluationResultRepository evaluationRepo;
    
    @Autowired
    private AiEvaluationService aiEvaluationService;
    
    @Autowired
    private JobPostRepository jobPostRepository;
    
    @Autowired
    private ResumeRepository resumeRepository;

    public List<ApplicationResponseDTO> getApplicationsForJob(Long jobPostId) {
        List<Application> applications = applicationRepository.findByJobPostId(jobPostId);
        List<ApplicationResponseDTO> response = new ArrayList<>();

        for (Application app : applications) {
//            AiEvaluationResult eval = evaluationRepo.findByApplication(app);
//            ApplicationResponseDTO dto = new ApplicationResponseDTO();
//            dto.setCandidateName(app.getCandidate().getEmail());
//            dto.setEmail(app.getCandidate().getEmail());
//            dto.setResumeUrl(app.getResume().getFileUrl());
//            dto.setAppliedAt(app.getAppliedAt());
//            dto.setStatus(app.getStatus().name());
//            if (eval != null) {
//                dto.setMatchScore(eval.getMatchScore());
//                dto.setSummary(eval.getSummary());
//            }
//            response.add(dto);
        }

        return response;
    }
    
    public Application applyToJob(Long jobId, Long resumeId) {
        JobPost jobPost = jobPostRepository.findById(jobId).orElseThrow();
        Resume resume = resumeRepository.findById(resumeId).orElseThrow();
        Application app = new Application();
        app.setJobPost(jobPost);
//        app.setCandidate(candidate);
        app.setResume(resume);
        app.setStatus(ApplicationStatus.PENDING);
        app = applicationRepository.save(app);
        aiEvaluationService.evaluateResumeAsync(app); 
        return app;
    }
}
