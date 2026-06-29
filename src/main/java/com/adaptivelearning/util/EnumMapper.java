package com.adaptivelearning.util;

import com.adaptivelearning.entity.Node;
import com.adaptivelearning.entity.Rule;

public final class EnumMapper {

    private EnumMapper() {}

    public static Node.NodeType toNodeType(String type) {
        if (type == null) {
            return null;
        }
        return Node.NodeType.valueOf(type.toUpperCase());
    }

    public static String fromNodeType(Node.NodeType type) {
        return type == null ? null : type.name().toLowerCase();
    }

    public static Rule.RuleType toRuleType(String type) {
        if (type == null) {
            return null;
        }
        return Rule.RuleType.valueOf(type.toUpperCase());
    }

    public static String fromRuleType(Rule.RuleType type) {
        return type == null ? null : type.name().toLowerCase();
    }

    public static Rule.Operator toOperator(String operator) {
        if (operator == null) {
            return null;
        }
        return switch (operator.toLowerCase()) {
            case "eq", "equal" -> Rule.Operator.EQ;
            case "gt", "greater_than" -> Rule.Operator.GT;
            case "gte", "greater_than_equal" -> Rule.Operator.GTE;
            case "lt", "less_than" -> Rule.Operator.LT;
            case "lte", "less_than_equal" -> Rule.Operator.LTE;
            case "between" -> Rule.Operator.BETWEEN;
            default -> Rule.Operator.valueOf(operator.toUpperCase());
        };
    }

    public static String fromOperator(Rule.Operator operator) {
        if (operator == null) {
            return null;
        }
        return switch (operator) {
            case EQ -> "eq";
            case GT -> "gt";
            case GTE -> "gte";
            case LT -> "lt";
            case LTE -> "lte";
            case BETWEEN -> "between";
        };
    }

    public static Rule.LogicalOperator toLogicalOperator(String operator) {
        if (operator == null) {
            return null;
        }
        return Rule.LogicalOperator.valueOf(operator.toUpperCase());
    }

    public static String fromLogicalOperator(Rule.LogicalOperator operator) {
        return operator == null ? null : operator.name().toLowerCase();
    }
}
