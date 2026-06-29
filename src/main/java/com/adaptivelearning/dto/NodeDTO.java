package com.adaptivelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NodeDTO {
    private Long id;
    
    @NotBlank(message = "React Flow ID is required")
    private String reactFlowId;
    
    @NotBlank(message = "Type is required")
    private String type;
    
    @NotBlank(message = "Label is required")
    private String label;
    
    private String description;
    private Integer duration;
    private String difficulty;
    private Integer questions;
    private String parentGroup;
    private String assignmentConditionsJson;

    @NotNull(message = "Position X is required")
    private Double positionX;
    
    @NotNull(message = "Position Y is required")
    private Double positionY;
}
