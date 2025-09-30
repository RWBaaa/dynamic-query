package com.query.dynamicquery.view;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class Pagination {
    private int page = 1;
    private int size = 20;
    private boolean needTotal = true;
    
    public Pagination() {}
    
    public Pagination(int page, int size) {
        this.page = page;
        this.size = size;
    }
}