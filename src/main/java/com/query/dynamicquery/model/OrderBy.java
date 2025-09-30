package com.query.dynamicquery.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderBy {
    private String field;
    private boolean ascending = true;
    
    public OrderBy(String field) {
        this.field = field;
    }
}