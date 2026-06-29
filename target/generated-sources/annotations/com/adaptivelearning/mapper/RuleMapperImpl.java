package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.RuleDTO;
import com.adaptivelearning.entity.Rule;
import com.adaptivelearning.util.EnumMapper;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-29T09:36:46+0530",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class RuleMapperImpl implements RuleMapper {

    @Override
    public RuleDTO toDTO(Rule rule) {
        if ( rule == null ) {
            return null;
        }

        RuleDTO ruleDTO = new RuleDTO();

        ruleDTO.setFieldName( rule.getFieldName() );
        ruleDTO.setId( rule.getId() );
        ruleDTO.setValue1( rule.getValue1() );
        ruleDTO.setValue2( rule.getValue2() );

        ruleDTO.setRuleType( EnumMapper.fromRuleType(rule.getRuleType()) );
        ruleDTO.setOperator( EnumMapper.fromOperator(rule.getOperator()) );
        ruleDTO.setLogicalOperator( EnumMapper.fromLogicalOperator(rule.getLogicalOperator()) );

        return ruleDTO;
    }

    @Override
    public Rule toEntity(RuleDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Rule rule = new Rule();

        rule.setFieldName( dto.getFieldName() );
        rule.setId( dto.getId() );
        rule.setValue1( dto.getValue1() );
        rule.setValue2( dto.getValue2() );

        rule.setRuleType( EnumMapper.toRuleType(dto.getRuleType()) );
        rule.setOperator( EnumMapper.toOperator(dto.getOperator()) );
        rule.setLogicalOperator( EnumMapper.toLogicalOperator(dto.getLogicalOperator()) );

        return rule;
    }

    @Override
    public void updateEntityFromDTO(RuleDTO dto, Rule entity) {
        if ( dto == null ) {
            return;
        }

        entity.setFieldName( dto.getFieldName() );
        entity.setValue1( dto.getValue1() );
        entity.setValue2( dto.getValue2() );

        entity.setRuleType( EnumMapper.toRuleType(dto.getRuleType()) );
        entity.setOperator( EnumMapper.toOperator(dto.getOperator()) );
        entity.setLogicalOperator( EnumMapper.toLogicalOperator(dto.getLogicalOperator()) );
    }
}
