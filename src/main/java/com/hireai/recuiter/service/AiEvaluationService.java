package com.hireai.recuiter.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hireai.recuiter.model.AiEvaluationResult;
import com.hireai.recuiter.model.Application;
import com.hireai.recuiter.repository.AiEvaluationResultRepository;

@Service
public class AiEvaluationService {

    @Autowired
    private AiEvaluationResultRepository evaluationRepo;

    @Autowired
    private GeminiClient geminiClient;

    public void evaluateResumeAsync(Application app) {
        String jd = app.getJobPost().getFullDescription();
        String resumeText = app.getResume().getParsedText();

        String prompt = String.format("""
            Compare this resume with the job description.
            Give a match score between 0 to 1 and write a brief summary.

            Job Description:
            %s

            Resume:
            %s
        """, jd, resumeText);

        String geminiResponse = geminiClient.callGemini(prompt);
        double score = extractScoreFromResponse(geminiResponse);

        AiEvaluationResult result = new AiEvaluationResult();
        result.setApplication(app);
        result.setSummary(geminiResponse);
        result.setMatchScore(score);
        evaluationRepo.save(result);
    }

    private double extractScoreFromResponse(String response) {
        return response.contains("0.9") ? 0.9 : 0.75;
    }
}

