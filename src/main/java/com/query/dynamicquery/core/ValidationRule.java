package com.query.dynamicquery.core;

// 验证规则
public class ValidationRule {
    private String type;        // required, min, max, pattern, etc.
    private Object value;       // 验证值
    private String message;     // 错误消息
    
    public ValidationRule(String type, Object value, String message) {
        this.type = type;
        this.value = value;
        this.message = message;
    }
    
    // Getters and Setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Object getValue() { return value; }
    public void setValue(Object value) { this.value = value; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}