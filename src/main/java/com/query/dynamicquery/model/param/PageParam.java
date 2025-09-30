package com.query.dynamicquery.model.param;

// 分页参数
public class PageParam {
    private int page = 1;
    private int size = 20;
    
    // getters and setters
    public int getPage() { return page; }
    public void setPage(int page) { this.page = page; }
    
    public int getSize() { return size; }
    public void setSize(int size) { this.size = size; }
}