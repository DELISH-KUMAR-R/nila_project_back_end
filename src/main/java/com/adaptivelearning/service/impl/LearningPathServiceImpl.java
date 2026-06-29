package com.adaptivelearning.service.impl;

import com.adaptivelearning.dto.*;
import com.adaptivelearning.entity.*;
import com.adaptivelearning.mapper.EdgeMapper;
import com.adaptivelearning.mapper.LearningPathMapper;
import com.adaptivelearning.mapper.NodeMapper;
import com.adaptivelearning.repository.LearningPathRepository;
import com.adaptivelearning.service.LearningPathService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class LearningPathServiceImpl implements LearningPathService {

    private final LearningPathRepository repository;
    private final LearningPathMapper mapper;
    private final NodeMapper nodeMapper;
    private final EdgeMapper edgeMapper;

    @Override
    @Transactional
    public LearningPathDTO createLearningPath(LearningPathDTO dto) {
        LearningPath learningPath = mapper.toEntity(dto);
        attachGraph(learningPath);
        return mapper.toDTO(repository.save(learningPath));
    }

    @Override
    public LearningPathDTO getLearningPath(Long id) {
        LearningPath learningPath = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Learning path not found with id: " + id));
        return mapper.toDTO(learningPath);
    }

    @Override
    @Transactional
    public LearningPathDTO updateLearningPath(Long id, LearningPathDTO dto) {
        LearningPath learningPath = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Learning path not found with id: " + id));

        learningPath.setName(dto.getName());
        learningPath.setDescription(dto.getDescription());
        if (dto.getIsPublished() != null) {
            learningPath.setIsPublished(dto.getIsPublished());
        }

        learningPath.getNodes().clear();
        learningPath.getEdges().clear();

        if (dto.getNodes() != null) {
            dto.getNodes().forEach(nodeDTO -> {
                Node node = nodeMapper.toEntity(nodeDTO);
                node.setLearningPath(learningPath);
                learningPath.getNodes().add(node);
            });
        }

        if (dto.getEdges() != null) {
            dto.getEdges().forEach(edgeDTO -> {
                Edge edge = edgeMapper.toEntity(edgeDTO);
                edge.setLearningPath(learningPath);
                linkEdgeNodes(learningPath, edge);
                if (edge.getRules() != null) {
                    edge.getRules().forEach(rule -> rule.setEdge(edge));
                }
                learningPath.getEdges().add(edge);
            });
        }

        return mapper.toDTO(repository.save(learningPath));
    }

    @Override
    @Transactional
    public void deleteLearningPath(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Learning path not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public List<LearningPathDTO> getAllLearningPaths() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    @Override
    public EvaluateResponseDTO evaluate(Long id, EvaluateRequestDTO request) {
        LearningPath learningPath = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Learning path not found with id: " + id));

        List<Edge> outgoing = learningPath.getEdges().stream()
            .filter(edge -> edge.getSourceId().equals(request.getCurrentNodeId()))
            .toList();

        if (outgoing.isEmpty()) {
            return new EvaluateResponseDTO(null, null, "No outgoing edges from current node");
        }

        Map<String, Object> data = request.getLearnerData() != null ? request.getLearnerData() : Map.of();

        for (Edge edge : outgoing) {
            if (edge.getRules() == null || edge.getRules().isEmpty()) {
                return new EvaluateResponseDTO(edge.getTargetId(), edge.getReactFlowId(), "Default route");
            }
            if (evaluateRules(edge.getRules(), data)) {
                return new EvaluateResponseDTO(edge.getTargetId(), edge.getReactFlowId(), "Conditional route matched");
            }
        }

        return new EvaluateResponseDTO(null, null, "No matching route found");
    }

    private void attachGraph(LearningPath learningPath) {
        if (learningPath.getNodes() != null) {
            learningPath.getNodes().forEach(node -> node.setLearningPath(learningPath));
        }
        if (learningPath.getEdges() != null) {
            learningPath.getEdges().forEach(edge -> {
                edge.setLearningPath(learningPath);
                linkEdgeNodes(learningPath, edge);
                if (edge.getRules() != null) {
                    edge.getRules().forEach(rule -> rule.setEdge(edge));
                }
            });
        }
    }

    private void linkEdgeNodes(LearningPath learningPath, Edge edge) {
        learningPath.getNodes().stream()
            .filter(node -> node.getReactFlowId().equals(edge.getSourceId()))
            .findFirst()
            .ifPresent(edge::setSourceNode);
        learningPath.getNodes().stream()
            .filter(node -> node.getReactFlowId().equals(edge.getTargetId()))
            .findFirst()
            .ifPresent(edge::setTargetNode);
    }

    private boolean evaluateRules(List<Rule> rules, Map<String, Object> data) {
        if (rules.isEmpty()) {
            return true;
        }

        boolean result = evaluateSingleRule(rules.get(0), data);
        for (int i = 1; i < rules.size(); i++) {
            Rule rule = rules.get(i);
            Rule previous = rules.get(i - 1);
            boolean current = evaluateSingleRule(rule, data);
            if (previous.getLogicalOperator() == Rule.LogicalOperator.OR) {
                result = result || current;
            } else {
                result = result && current;
            }
        }
        return result;
    }

    private boolean evaluateSingleRule(Rule rule, Map<String, Object> data) {
        String field = rule.getFieldName();
        Object raw = data.get(field);
        if (raw == null) {
            return false;
        }

        try {
            double actual = Double.parseDouble(raw.toString());
            double v1 = rule.getValue1() != null ? Double.parseDouble(rule.getValue1()) : 0;
            double v2 = rule.getValue2() != null ? Double.parseDouble(rule.getValue2()) : 0;

            return switch (rule.getOperator()) {
                case EQ -> actual == v1;
                case GT -> actual > v1;
                case GTE -> actual >= v1;
                case LT -> actual < v1;
                case LTE -> actual <= v1;
                case BETWEEN -> actual >= v1 && actual <= v2;
            };
        } catch (NumberFormatException ex) {
            String actual = raw.toString();
            return switch (rule.getOperator()) {
                case EQ -> actual.equalsIgnoreCase(rule.getValue1());
                default -> false;
            };
        }
    }
}
