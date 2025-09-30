package com.query.dynamicquery.view.request;

public class QueryConditionRequest {
    private String field;
    private String operator;
    private Object value;
    private String logicalOperator = "AND";
    
    // getter/setter
    public String getField() { return field; }
    public void setField(String field) { this.field = field; }
    
    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }
    
    public Object getValue() { return value; }
    public void setValue(Object value) { this.value = value; }
    
    public String getLogicalOperator() { return logicalOperator; }
    public void setLogicalOperator(String logicalOperator) { this.logicalOperator = logicalOperator; }
}