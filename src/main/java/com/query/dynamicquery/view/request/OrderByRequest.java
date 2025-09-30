package com.query.dynamicquery.view.request;

public class OrderByRequest {
    private String field;
    private boolean ascending = true;
    
    // getter/setter
    public String getField() { return field; }
    public void setField(String field) { this.field = field; }
    
    public boolean isAscending() { return ascending; }
    public void setAscending(boolean ascending) { this.ascending = ascending; }
}