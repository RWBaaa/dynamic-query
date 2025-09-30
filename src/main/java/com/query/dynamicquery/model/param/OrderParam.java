package com.query.dynamicquery.model.param;

// 排序参数
public class OrderParam {
    private String field;
    private boolean ascending = true;
    
    // getters and setters
    public String getField() { return field; }
    public void setField(String field) { this.field = field; }
    
    public boolean isAscending() { return ascending; }
    public void setAscending(boolean ascending) { this.ascending = ascending; }
}