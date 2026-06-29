package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.EdgeDTO;
import com.adaptivelearning.dto.LearningPathDTO;
import com.adaptivelearning.dto.NodeDTO;
import com.adaptivelearning.entity.Edge;
import com.adaptivelearning.entity.LearningPath;
import com.adaptivelearning.entity.Node;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-29T09:50:04+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class LearningPathMapperImpl implements LearningPathMapper {

    @Autowired
    private NodeMapper nodeMapper;
    @Autowired
    private EdgeMapper edgeMapper;

    @Override
    public LearningPathDTO toDTO(LearningPath learningPath) {
        if ( learningPath == null ) {
            return null;
        }

        LearningPathDTO learningPathDTO = new LearningPathDTO();

        learningPathDTO.setNodes( nodeListToNodeDTOList( learningPath.getNodes() ) );
        learningPathDTO.setEdges( edgeListToEdgeDTOList( learningPath.getEdges() ) );
        learningPathDTO.setId( learningPath.getId() );
        learningPathDTO.setName( learningPath.getName() );
        learningPathDTO.setDescription( learningPath.getDescription() );
        learningPathDTO.setIsPublished( learningPath.getIsPublished() );
        learningPathDTO.setCreatedAt( learningPath.getCreatedAt() );
        learningPathDTO.setUpdatedAt( learningPath.getUpdatedAt() );

        return learningPathDTO;
    }

    @Override
    public LearningPath toEntity(LearningPathDTO dto) {
        if ( dto == null ) {
            return null;
        }

        LearningPath learningPath = new LearningPath();

        learningPath.setNodes( nodeDTOListToNodeList( dto.getNodes() ) );
        learningPath.setEdges( edgeDTOListToEdgeList( dto.getEdges() ) );
        learningPath.setId( dto.getId() );
        learningPath.setName( dto.getName() );
        learningPath.setDescription( dto.getDescription() );
        learningPath.setIsPublished( dto.getIsPublished() );

        return learningPath;
    }

    @Override
    public void updateEntityFromDTO(LearningPathDTO dto, LearningPath entity) {
        if ( dto == null ) {
            return;
        }

        if ( entity.getNodes() != null ) {
            List<Node> list = nodeDTOListToNodeList( dto.getNodes() );
            if ( list != null ) {
                entity.getNodes().clear();
                entity.getNodes().addAll( list );
            }
            else {
                entity.setNodes( null );
            }
        }
        else {
            List<Node> list = nodeDTOListToNodeList( dto.getNodes() );
            if ( list != null ) {
                entity.setNodes( list );
            }
        }
        if ( entity.getEdges() != null ) {
            List<Edge> list1 = edgeDTOListToEdgeList( dto.getEdges() );
            if ( list1 != null ) {
                entity.getEdges().clear();
                entity.getEdges().addAll( list1 );
            }
            else {
                entity.setEdges( null );
            }
        }
        else {
            List<Edge> list1 = edgeDTOListToEdgeList( dto.getEdges() );
            if ( list1 != null ) {
                entity.setEdges( list1 );
            }
        }
        entity.setName( dto.getName() );
        entity.setDescription( dto.getDescription() );
        entity.setIsPublished( dto.getIsPublished() );
    }

    protected List<NodeDTO> nodeListToNodeDTOList(List<Node> list) {
        if ( list == null ) {
            return null;
        }

        List<NodeDTO> list1 = new ArrayList<NodeDTO>( list.size() );
        for ( Node node : list ) {
            list1.add( nodeMapper.toDTO( node ) );
        }

        return list1;
    }

    protected List<EdgeDTO> edgeListToEdgeDTOList(List<Edge> list) {
        if ( list == null ) {
            return null;
        }

        List<EdgeDTO> list1 = new ArrayList<EdgeDTO>( list.size() );
        for ( Edge edge : list ) {
            list1.add( edgeMapper.toDTO( edge ) );
        }

        return list1;
    }

    protected List<Node> nodeDTOListToNodeList(List<NodeDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Node> list1 = new ArrayList<Node>( list.size() );
        for ( NodeDTO nodeDTO : list ) {
            list1.add( nodeMapper.toEntity( nodeDTO ) );
        }

        return list1;
    }

    protected List<Edge> edgeDTOListToEdgeList(List<EdgeDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Edge> list1 = new ArrayList<Edge>( list.size() );
        for ( EdgeDTO edgeDTO : list ) {
            list1.add( edgeMapper.toEntity( edgeDTO ) );
        }

        return list1;
    }
}
