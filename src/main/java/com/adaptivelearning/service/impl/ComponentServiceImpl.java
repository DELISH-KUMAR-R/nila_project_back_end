package com.adaptivelearning.service.impl;

import com.adaptivelearning.dto.ComponentDTO;
import com.adaptivelearning.service.ComponentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ComponentServiceImpl implements ComponentService {

    @Override
    public List<ComponentDTO> getAllComponents() {
        return List.of(
            new ComponentDTO(
                "cmp-assess-math-1",
                "Math Module 1 Assessment",
                "Baseline math diagnostic used to route learners.",
                "assessment",
                35,
                Map.of("assessment", Map.of("maxScore", 100, "passingScore", 50))
            ),
            new ComponentDTO(
                "cmp-unit-reading-1",
                "Reading & Comp Module",
                "Reading comprehension learning unit.",
                "unit",
                40,
                Map.of("unit", Map.of("recommendedMinutes", 40))
            ),
            new ComponentDTO(
                "cmp-assess-reading-1",
                "Reading Assessment",
                "Reading comprehension checkpoint quiz.",
                "assessment",
                25,
                Map.of("assessment", Map.of("maxScore", 100, "passingScore", 60))
            )
        );
    }
}
