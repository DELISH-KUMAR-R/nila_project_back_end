package com.adaptivelearning.controller;

import com.adaptivelearning.dto.ComponentDTO;
import com.adaptivelearning.dto.ComponentsResponseDTO;
import com.adaptivelearning.service.ComponentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/components")
@RequiredArgsConstructor
@Tag(name = "Components", description = "API for available draggable content")
@CrossOrigin(origins = "*")
public class ComponentController {

    private final ComponentService service;

    @GetMapping
    public ComponentsResponseDTO getComponents() {
        var items = service.getAllComponents();
        return new ComponentsResponseDTO(items, items.size());
    }
}
