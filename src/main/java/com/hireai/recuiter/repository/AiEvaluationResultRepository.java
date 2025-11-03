package com.hireai.recuiter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hireai.recuiter.model.AiEvaluationResult;
import com.hireai.recuiter.model.Application;

@Repository
public interface AiEvaluationResultRepository  extends JpaRepository<AiEvaluationResult, Long>{

	AiEvaluationResult findByApplication(Application app);

}
