package com.adaptivelearning.service;

import com.adaptivelearning.dto.EvaluateRequestDTO;
import com.adaptivelearning.dto.EvaluateResponseDTO;
import com.adaptivelearning.dto.LearningPathDTO;

import java.util.List;

public interface LearningPathService {
    LearningPathDTO createLearningPath(LearningPathDTO dto);
    LearningPathDTO getLearningPath(Long id);
    LearningPathDTO updateLearningPath(Long id, LearningPathDTO dto);
    void deleteLearningPath(Long id);
    List<LearningPathDTO> getAllLearningPaths();
    EvaluateResponseDTO evaluate(Long id, EvaluateRequestDTO request);
}
