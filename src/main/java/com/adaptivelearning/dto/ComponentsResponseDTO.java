package com.adaptivelearning.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComponentsResponseDTO {
    private List<ComponentDTO> items;
    private Integer totalCount;
}
