package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.ComponentDTO;
import com.adaptivelearning.entity.Component;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ComponentMapper {
    ComponentDTO toDTO(Component component);
}
