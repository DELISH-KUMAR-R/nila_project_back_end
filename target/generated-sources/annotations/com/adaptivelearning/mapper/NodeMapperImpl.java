package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.NodeDTO;
import com.adaptivelearning.entity.Node;
import com.adaptivelearning.util.EnumMapper;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-29T09:50:03+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class NodeMapperImpl implements NodeMapper {

    @Override
    public NodeDTO toDTO(Node node) {
        if ( node == null ) {
            return null;
        }

        NodeDTO nodeDTO = new NodeDTO();

        nodeDTO.setAssignmentConditionsJson( node.getAssignmentConditionsJson() );
        nodeDTO.setId( node.getId() );
        nodeDTO.setReactFlowId( node.getReactFlowId() );
        nodeDTO.setLabel( node.getLabel() );
        nodeDTO.setDescription( node.getDescription() );
        nodeDTO.setDuration( node.getDuration() );
        nodeDTO.setDifficulty( node.getDifficulty() );
        nodeDTO.setQuestions( node.getQuestions() );
        nodeDTO.setParentGroup( node.getParentGroup() );
        nodeDTO.setPositionX( node.getPositionX() );
        nodeDTO.setPositionY( node.getPositionY() );

        nodeDTO.setType( EnumMapper.fromNodeType(node.getType()) );

        return nodeDTO;
    }

    @Override
    public Node toEntity(NodeDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Node node = new Node();

        node.setAssignmentConditionsJson( dto.getAssignmentConditionsJson() );
        node.setId( dto.getId() );
        node.setReactFlowId( dto.getReactFlowId() );
        node.setLabel( dto.getLabel() );
        node.setDescription( dto.getDescription() );
        node.setDuration( dto.getDuration() );
        node.setDifficulty( dto.getDifficulty() );
        node.setQuestions( dto.getQuestions() );
        node.setParentGroup( dto.getParentGroup() );
        node.setPositionX( dto.getPositionX() );
        node.setPositionY( dto.getPositionY() );

        node.setType( EnumMapper.toNodeType(dto.getType()) );

        return node;
    }

    @Override
    public void updateEntityFromDTO(NodeDTO dto, Node entity) {
        if ( dto == null ) {
            return;
        }

        entity.setReactFlowId( dto.getReactFlowId() );
        entity.setLabel( dto.getLabel() );
        entity.setDescription( dto.getDescription() );
        entity.setDuration( dto.getDuration() );
        entity.setDifficulty( dto.getDifficulty() );
        entity.setQuestions( dto.getQuestions() );
        entity.setParentGroup( dto.getParentGroup() );
        entity.setAssignmentConditionsJson( dto.getAssignmentConditionsJson() );
        entity.setPositionX( dto.getPositionX() );
        entity.setPositionY( dto.getPositionY() );

        entity.setType( EnumMapper.toNodeType(dto.getType()) );
    }
}
