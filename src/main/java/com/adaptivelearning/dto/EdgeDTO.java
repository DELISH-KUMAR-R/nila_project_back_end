package com.adaptivelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EdgeDTO {
    private Long id;
    
    @NotBlank(message = "React Flow ID is required")
    private String reactFlowId;
    
    @NotBlank(message = "Source ID is required")
    private String sourceId;
    
    @NotBlank(message = "Target ID is required")
    private String targetId;
    
    private String label;
    private List<RuleDTO> rules;
}
