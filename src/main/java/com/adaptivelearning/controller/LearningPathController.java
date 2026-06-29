package com.adaptivelearning.controller;

import com.adaptivelearning.dto.EvaluateRequestDTO;
import com.adaptivelearning.dto.EvaluateResponseDTO;
import com.adaptivelearning.dto.LearningPathDTO;
import com.adaptivelearning.service.LearningPathService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/learning-paths")
@RequiredArgsConstructor
@Tag(name = "Learning Paths", description = "API for managing learning paths")
@CrossOrigin(origins = "*")
public class LearningPathController {

    private final LearningPathService service;

    @GetMapping
    public ResponseEntity<List<LearningPathDTO>> getAllLearningPaths() {
        return ResponseEntity.ok(service.getAllLearningPaths());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LearningPathDTO> getLearningPath(@PathVariable Long id) {
        return ResponseEntity.ok(service.getLearningPath(id));
    }

    @PostMapping
    public ResponseEntity<LearningPathDTO> createLearningPath(@Valid @RequestBody LearningPathDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createLearningPath(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LearningPathDTO> updateLearningPath(
        @PathVariable Long id,
        @Valid @RequestBody LearningPathDTO dto
    ) {
        return ResponseEntity.ok(service.updateLearningPath(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLearningPath(@PathVariable Long id) {
        service.deleteLearningPath(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/evaluate")
    public ResponseEntity<EvaluateResponseDTO> evaluate(
        @PathVariable Long id,
        @RequestBody EvaluateRequestDTO request
    ) {
        return ResponseEntity.ok(service.evaluate(id, request));
    }
}
