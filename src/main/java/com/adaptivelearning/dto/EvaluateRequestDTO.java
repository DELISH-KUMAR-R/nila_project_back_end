package com.adaptivelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EvaluateRequestDTO {
    private String currentNodeId;
    private Map<String, Object> learnerData;
}
