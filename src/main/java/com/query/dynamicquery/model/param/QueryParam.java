package com.query.dynamicquery.model.param;

// 查询参数
public class QueryParam {
    private String field;
    private String operator;
    private Object value;
    private String valueType;
    private String logicalOperator = "AND";
    
    // getters and setters
    public String getField() { return field; }
    public void setField(String field) { this.field = field; }
    
    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }
    
    public Object getValue() { return value; }
    public void setValue(Object value) { this.value = value; }
    
    public String getValueType() { return valueType; }
    public void setValueType(String valueType) { this.valueType = valueType; }
    
    public String getLogicalOperator() { return logicalOperator; }
    public void setLogicalOperator(String logicalOperator) { this.logicalOperator = logicalOperator; }
}