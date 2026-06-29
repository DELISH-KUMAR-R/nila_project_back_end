package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.NodeDTO;
import com.adaptivelearning.entity.Node;
import com.adaptivelearning.util.EnumMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", imports = {EnumMapper.class})
public interface NodeMapper {

    @Mapping(target = "assignmentConditionsJson", source = "assignmentConditionsJson")
    @Mapping(target = "type", expression = "java(EnumMapper.fromNodeType(node.getType()))")
    NodeDTO toDTO(Node node);

    @Mapping(target = "type", expression = "java(EnumMapper.toNodeType(dto.getType()))")
    @Mapping(target = "learningPath", ignore = true)
    @Mapping(target = "outgoingEdges", ignore = true)
    @Mapping(target = "incomingEdges", ignore = true)
    @Mapping(target = "assignmentConditionsJson", source = "assignmentConditionsJson")
    Node toEntity(NodeDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "type", expression = "java(EnumMapper.toNodeType(dto.getType()))")
    @Mapping(target = "learningPath", ignore = true)
    @Mapping(target = "outgoingEdges", ignore = true)
    @Mapping(target = "incomingEdges", ignore = true)
    void updateEntityFromDTO(NodeDTO dto, @MappingTarget Node entity);
}
