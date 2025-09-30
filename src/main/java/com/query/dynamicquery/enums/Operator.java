package com.query.dynamicquery.enums;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum Operator {
    EQUALS("等于", "="),
    NOT_EQUALS("不等于", "!="),
    CONTAINS("包含", "LIKE"),
    NOT_CONTAINS("不包含", "NOT LIKE"),
    STARTS_WITH("开头为", "LIKE"),
    ENDS_WITH("结尾为", "LIKE"),
    IS_EMPTY("为空", "IS NULL"),
    IS_NOT_EMPTY("不为空", "IS NOT NULL"),
    GREATER_THAN("大于", ">"),
    LESS_THAN("小于", "<"),
    GREATER_THAN_EQUALS("大于等于", ">="),
    LESS_THAN_EQUALS("小于等于", "<="),
    IN("在...中", "IN"),
    NOT_IN("不在...中", "NOT IN"),
    BETWEEN("在...之间", "BETWEEN");

    private final String description;
    private final String symbol;

    Operator(String description, String symbol) {
        this.description = description;
        this.symbol = symbol;
    }

    public String getDescription() { return description; }
    public String getSymbol() { return symbol; }

    public static List<Operator> getSupportedOperators(FieldType fieldType) {
        List<Operator> operators = new ArrayList<>();
        
        switch (fieldType) {
            case STRING:
                operators.addAll(Arrays.asList(
                    EQUALS, NOT_EQUALS, CONTAINS, NOT_CONTAINS,
                    STARTS_WITH, ENDS_WITH, IS_EMPTY, IS_NOT_EMPTY,
                    IN, NOT_IN
                ));
                break;
            case NUMBER:
            case DATE:
            case DATETIME:
                operators.addAll(Arrays.asList(
                    EQUALS, NOT_EQUALS, GREATER_THAN, LESS_THAN,
                    GREATER_THAN_EQUALS, LESS_THAN_EQUALS, 
                    IS_EMPTY, IS_NOT_EMPTY, IN, NOT_IN, BETWEEN
                ));
                break;
            case BOOLEAN:
                operators.addAll(Arrays.asList(EQUALS, NOT_EQUALS));
                break;
        }
        
        return operators;
    }
    
    public static List<String> getAllOperatorCodes() {
        List<String> codes = new ArrayList<>();
        for (Operator op : values()) {
            codes.add(op.name());
        }
        return codes;
    }
}