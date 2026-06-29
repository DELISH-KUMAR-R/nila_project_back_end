package com.adaptivelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EvaluateResponseDTO {
    private String nextNodeId;
    private String matchedEdgeId;
    private String message;
}
