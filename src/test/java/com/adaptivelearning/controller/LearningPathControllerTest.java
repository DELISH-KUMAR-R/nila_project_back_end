package com.adaptivelearning.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.List;
import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class LearningPathControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createGetUpdateDeleteLearningPath() throws Exception {
        Map<String, Object> payload = Map.of(
            "name", "Test Path",
            "description", "Integration test path",
            "nodes", List.of(
                Map.of(
                    "reactFlowId", "n1",
                    "type", "start",
                    "label", "Start",
                    "positionX", 100,
                    "positionY", 50
                ),
                Map.of(
                    "reactFlowId", "n2",
                    "type", "section",
                    "label", "Section A",
                    "positionX", 100,
                    "positionY", 150
                )
            ),
            "edges", List.of(
                Map.of(
                    "reactFlowId", "e1",
                    "sourceId", "n1",
                    "targetId", "n2",
                    "rules", List.of(
                        Map.of(
                            "ruleType", "assessment",
                            "metric", "score",
                            "operator", "gte",
                            "value1", "80"
                        )
                    )
                )
            )
        );

        MvcResult createResult = mockMvc.perform(post("/api/learning-paths")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(payload)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.name", is("Test Path")))
            .andExpect(jsonPath("$.nodes", hasSize(2)))
            .andExpect(jsonPath("$.edges[0].rules[0].metric", is("score")))
            .andExpect(jsonPath("$.edges[0].rules[0].operator", is("gte")))
            .andReturn();

        Number id = objectMapper.readTree(createResult.getResponse().getContentAsString()).get("id").numberValue();

        mockMvc.perform(get("/api/learning-paths/{id}", id))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nodes[0].reactFlowId", is("n1")));

        Map<String, Object> updatePayload = Map.of(
            "name", "Updated Path",
            "nodes", List.of(
                Map.of(
                    "reactFlowId", "n1",
                    "type", "start",
                    "label", "Start",
                    "positionX", 120,
                    "positionY", 60
                )
            ),
            "edges", List.of()
        );

        mockMvc.perform(put("/api/learning-paths/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatePayload)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name", is("Updated Path")))
            .andExpect(jsonPath("$.nodes", hasSize(1)));

        mockMvc.perform(delete("/api/learning-paths/{id}", id))
            .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/learning-paths/{id}", id))
            .andExpect(status().isNotFound());
    }

    @Test
    void evaluate_returnsNextNodeWhenRuleMatches() throws Exception {
        Map<String, Object> payload = Map.of(
            "name", "Evaluate Path",
            "nodes", List.of(
                Map.of("reactFlowId", "a", "type", "start", "label", "A", "positionX", 0, "positionY", 0),
                Map.of("reactFlowId", "b", "type", "section", "label", "B", "positionX", 0, "positionY", 100),
                Map.of("reactFlowId", "c", "type", "end", "label", "C", "positionX", 0, "positionY", 200)
            ),
            "edges", List.of(
                Map.of(
                    "reactFlowId", "e1",
                    "sourceId", "a",
                    "targetId", "b",
                    "rules", List.of()
                ),
                Map.of(
                    "reactFlowId", "e2",
                    "sourceId", "b",
                    "targetId", "c",
                    "rules", List.of(
                        Map.of(
                            "ruleType", "assessment",
                            "metric", "score",
                            "operator", "gte",
                            "value1", "70"
                        )
                    )
                )
            )
        );

        MvcResult createResult = mockMvc.perform(post("/api/learning-paths")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(payload)))
            .andExpect(status().isCreated())
            .andReturn();

        Number id = objectMapper.readTree(createResult.getResponse().getContentAsString()).get("id").numberValue();

        Map<String, Object> evaluateRequest = Map.of(
            "currentNodeId", "b",
            "learnerData", Map.of("score", 85)
        );

        mockMvc.perform(post("/api/learning-paths/{id}/evaluate", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(evaluateRequest)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nextNodeId", is("c")));
    }
}
