package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.LearningPathDTO;
import com.adaptivelearning.entity.LearningPath;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {NodeMapper.class, EdgeMapper.class})
public interface LearningPathMapper {
    
    @Mapping(target = "nodes", source = "nodes")
    @Mapping(target = "edges", source = "edges")
    LearningPathDTO toDTO(LearningPath learningPath);
    
    @Mapping(target = "nodes", source = "nodes")
    @Mapping(target = "edges", source = "edges")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    LearningPath toEntity(LearningPathDTO dto);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "nodes", source = "nodes")
    @Mapping(target = "edges", source = "edges")
    void updateEntityFromDTO(LearningPathDTO dto, @MappingTarget LearningPath entity);
}
