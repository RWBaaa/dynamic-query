package com.query.dynamicquery.view.request;

import com.query.dynamicquery.model.param.OrderParam;
import com.query.dynamicquery.model.param.PageParam;
import com.query.dynamicquery.model.param.QueryParam;

import java.util.ArrayList;
import java.util.List;

// 通用查询请求
public class GenericQueryRequest {
    private String entityClass;
    private List<QueryParam> conditions = new ArrayList<>();
    private List<OrderParam> orders = new ArrayList<>();
    private PageParam page;
    
    // getters and setters
    public String getEntityClass() { return entityClass; }
    public void setEntityClass(String entityClass) { this.entityClass = entityClass; }
    
    public List<QueryParam> getConditions() { return conditions; }
    public void setConditions(List<QueryParam> conditions) { this.conditions = conditions; }
    
    public List<OrderParam> getOrders() { return orders; }
    public void setOrders(List<OrderParam> orders) { this.orders = orders; }
    
    public PageParam getPage() { return page; }
    public void setPage(PageParam page) { this.page = page; }
}