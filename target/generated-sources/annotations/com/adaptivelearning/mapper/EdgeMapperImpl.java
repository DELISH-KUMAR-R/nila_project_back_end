package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.EdgeDTO;
import com.adaptivelearning.dto.RuleDTO;
import com.adaptivelearning.entity.Edge;
import com.adaptivelearning.entity.Rule;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-29T09:36:46+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class EdgeMapperImpl implements EdgeMapper {

    @Autowired
    private RuleMapper ruleMapper;

    @Override
    public EdgeDTO toDTO(Edge edge) {
        if ( edge == null ) {
            return null;
        }

        EdgeDTO edgeDTO = new EdgeDTO();

        edgeDTO.setRules( ruleListToRuleDTOList( edge.getRules() ) );
        edgeDTO.setId( edge.getId() );
        edgeDTO.setLabel( edge.getLabel() );
        edgeDTO.setReactFlowId( edge.getReactFlowId() );
        edgeDTO.setSourceId( edge.getSourceId() );
        edgeDTO.setTargetId( edge.getTargetId() );

        return edgeDTO;
    }

    @Override
    public Edge toEntity(EdgeDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Edge edge = new Edge();

        edge.setRules( ruleDTOListToRuleList( dto.getRules() ) );
        edge.setId( dto.getId() );
        edge.setLabel( dto.getLabel() );
        edge.setReactFlowId( dto.getReactFlowId() );
        edge.setSourceId( dto.getSourceId() );
        edge.setTargetId( dto.getTargetId() );

        return edge;
    }

    @Override
    public void updateEntityFromDTO(EdgeDTO dto, Edge entity) {
        if ( dto == null ) {
            return;
        }

        if ( entity.getRules() != null ) {
            List<Rule> list = ruleDTOListToRuleList( dto.getRules() );
            if ( list != null ) {
                entity.getRules().clear();
                entity.getRules().addAll( list );
            }
            else {
                entity.setRules( null );
            }
        }
        else {
            List<Rule> list = ruleDTOListToRuleList( dto.getRules() );
            if ( list != null ) {
                entity.setRules( list );
            }
        }
        entity.setLabel( dto.getLabel() );
        entity.setReactFlowId( dto.getReactFlowId() );
        entity.setSourceId( dto.getSourceId() );
        entity.setTargetId( dto.getTargetId() );
    }

    protected List<RuleDTO> ruleListToRuleDTOList(List<Rule> list) {
        if ( list == null ) {
            return null;
        }

        List<RuleDTO> list1 = new ArrayList<RuleDTO>( list.size() );
        for ( Rule rule : list ) {
            list1.add( ruleMapper.toDTO( rule ) );
        }

        return list1;
    }

    protected List<Rule> ruleDTOListToRuleList(List<RuleDTO> list) {
        if ( list == null ) {
            return null;
        }

        List<Rule> list1 = new ArrayList<Rule>( list.size() );
        for ( RuleDTO ruleDTO : list ) {
            list1.add( ruleMapper.toEntity( ruleDTO ) );
        }

        return list1;
    }
}
