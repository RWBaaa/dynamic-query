package com.query.dynamicquery.model;

import com.query.dynamicquery.enums.FieldType;
import com.query.dynamicquery.enums.Operator;

import java.util.List;

/**
 * 条件构造器
 */
public class ConditionBuilder {
    private String field;
    private FieldType fieldType;
    
    private ConditionBuilder(String field, FieldType fieldType) {
        this.field = field;
        this.fieldType = fieldType;
    }
    
    public static ConditionBuilder field(String field, FieldType fieldType) {
        return new ConditionBuilder(field, fieldType);
    }
    
    public QueryCondition eq(Object value) {
        return new QueryCondition(field, Operator.EQUALS, value);
    }
    
    public QueryCondition notEquals(Object value) {
        return new QueryCondition(field, Operator.NOT_EQUALS, value);
    }
    
    public QueryCondition contains(Object value) {
        return new QueryCondition(field, Operator.CONTAINS, value);
    }
    
    public QueryCondition notContains(Object value) {
        return new QueryCondition(field, Operator.NOT_CONTAINS, value);
    }
    
    public QueryCondition startsWith(Object value) {
        return new QueryCondition(field, Operator.STARTS_WITH, value);
    }
    
    public QueryCondition endsWith(Object value) {
        return new QueryCondition(field, Operator.ENDS_WITH, value);
    }
    
    public QueryCondition isEmpty() {
        return new QueryCondition(field, Operator.IS_EMPTY, null);
    }
    
    public QueryCondition isNotEmpty() {
        return new QueryCondition(field, Operator.IS_NOT_EMPTY, null);
    }
    
    public QueryCondition greaterThan(Object value) {
        return new QueryCondition(field, Operator.GREATER_THAN, value);
    }
    
    public QueryCondition lessThan(Object value) {
        return new QueryCondition(field, Operator.LESS_THAN, value);
    }
    
    public QueryCondition greaterThanEquals(Object value) {
        return new QueryCondition(field, Operator.GREATER_THAN_EQUALS, value);
    }
    
    public QueryCondition lessThanEquals(Object value) {
        return new QueryCondition(field, Operator.LESS_THAN_EQUALS, value);
    }
    
    public QueryCondition in(List<?> values) {
        return new QueryCondition(field, Operator.IN, values);
    }
    
    public QueryCondition notIn(List<?> values) {
        return new QueryCondition(field, Operator.NOT_IN, values);
    }
    
    public QueryCondition between(Object startValue, Object endValue) {
        return new QueryCondition(field, Operator.BETWEEN, startValue, endValue);
    }
}