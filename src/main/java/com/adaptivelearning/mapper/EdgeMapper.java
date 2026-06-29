package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.EdgeDTO;
import com.adaptivelearning.entity.Edge;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = {RuleMapper.class})
public interface EdgeMapper {
    
    @Mapping(target = "rules", source = "rules")
    EdgeDTO toDTO(Edge edge);
    
    @Mapping(target = "learningPath", ignore = true)
    @Mapping(target = "sourceNode", ignore = true)
    @Mapping(target = "targetNode", ignore = true)
    @Mapping(target = "rules", source = "rules")
    Edge toEntity(EdgeDTO dto);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "learningPath", ignore = true)
    @Mapping(target = "sourceNode", ignore = true)
    @Mapping(target = "targetNode", ignore = true)
    @Mapping(target = "rules", source = "rules")
    void updateEntityFromDTO(EdgeDTO dto, @MappingTarget Edge entity);
}
