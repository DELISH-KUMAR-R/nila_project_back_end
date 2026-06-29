package com.adaptivelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComponentDTO {
    private String id;
    private String title;
    private String shortDescription;
    private String type;
    private Integer approximateDurationMinutes;
    private Map<String, Object> metadata;
}
