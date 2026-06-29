package com.adaptivelearning.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "rules")
@Data
public class Rule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rule_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private RuleType ruleType;

    @Column(name = "field_name")
    private String fieldName;

    @Column(name = "operator", nullable = false)
    @Enumerated(EnumType.STRING)
    private Operator operator;

    @Column(name = "value_1")
    private String value1;

    @Column(name = "value_2")
    private String value2;

    @Column(name = "logical_operator")
    @Enumerated(EnumType.STRING)
    private LogicalOperator logicalOperator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "edge_id", nullable = false)
    private Edge edge;

    public enum RuleType {
        ASSESSMENT, UNIT
    }

    /** Assessment operators per API contract: eq, gte, gt, lte, lt, between */
    public enum Operator {
        EQ, GT, GTE, LT, LTE, BETWEEN
    }

    public enum LogicalOperator {
        AND, OR
    }
}
