package com.query.dynamicquery.view;

import lombok.Data;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Data
public class QueryResult {
    private boolean success;
    private String error;
    private List<Map<String, Object>> data;
    private Long total;
    private Integer page;
    private Integer size;
    private Integer totalPages;
    private Date timestamp;
    private Map<String, Object> debugInfo;
}