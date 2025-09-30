package com.query.dynamicquery.model;

// 搜索条件DTO
public class SearchCondition {
    private String field;
    private String operator;
    private Object value;
    private String fieldType;
    private String logicalOperator = "AND";
    
    public boolean isValid() {
        return field != null && operator != null && value != null;
    }
    
    // getters and setters
    public String getField() { return field; }
    public void setField(String field) { this.field = field; }
    
    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }
    
    public Object getValue() { return value; }
    public void setValue(Object value) { this.value = value; }
    
    public String getFieldType() { return fieldType; }
    public void setFieldType(String fieldType) { this.fieldType = fieldType; }
    
    public String getLogicalOperator() { return logicalOperator; }
    public void setLogicalOperator(String logicalOperator) { this.logicalOperator = logicalOperator; }
}