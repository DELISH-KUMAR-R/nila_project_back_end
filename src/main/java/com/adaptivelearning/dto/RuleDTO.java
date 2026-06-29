package com.adaptivelearning.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RuleDTO {
    private Long id;
    private String ruleType;

    @JsonAlias("fieldName")
    private String metric;

    private String operator;
    private String value1;
    private String value2;
    private String logicalOperator;
}
