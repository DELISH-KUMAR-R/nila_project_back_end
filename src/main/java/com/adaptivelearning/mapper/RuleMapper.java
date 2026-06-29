package com.adaptivelearning.mapper;

import com.adaptivelearning.dto.RuleDTO;
import com.adaptivelearning.entity.Rule;
import com.adaptivelearning.util.EnumMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", imports = {EnumMapper.class})
public interface RuleMapper {

    @Mapping(target = "metric", source = "fieldName")
    @Mapping(target = "ruleType", expression = "java(EnumMapper.fromRuleType(rule.getRuleType()))")
    @Mapping(target = "operator", expression = "java(EnumMapper.fromOperator(rule.getOperator()))")
    @Mapping(target = "logicalOperator", expression = "java(EnumMapper.fromLogicalOperator(rule.getLogicalOperator()))")
    RuleDTO toDTO(Rule rule);

    @Mapping(target = "fieldName", source = "metric")
    @Mapping(target = "ruleType", expression = "java(EnumMapper.toRuleType(dto.getRuleType()))")
    @Mapping(target = "operator", expression = "java(EnumMapper.toOperator(dto.getOperator()))")
    @Mapping(target = "logicalOperator", expression = "java(EnumMapper.toLogicalOperator(dto.getLogicalOperator()))")
    @Mapping(target = "edge", ignore = true)
    Rule toEntity(RuleDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fieldName", source = "metric")
    @Mapping(target = "ruleType", expression = "java(EnumMapper.toRuleType(dto.getRuleType()))")
    @Mapping(target = "operator", expression = "java(EnumMapper.toOperator(dto.getOperator()))")
    @Mapping(target = "logicalOperator", expression = "java(EnumMapper.toLogicalOperator(dto.getLogicalOperator()))")
    @Mapping(target = "edge", ignore = true)
    void updateEntityFromDTO(RuleDTO dto, @MappingTarget Rule entity);
}
