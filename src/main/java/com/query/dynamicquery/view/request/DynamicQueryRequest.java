package com.query.dynamicquery.view.request;

import java.util.List;

// 请求DTO
public class DynamicQueryRequest {
    private String entityClass;
    private List<QueryConditionRequest> conditions;
    private List<OrderByRequest> orderBys;
    private Integer page;
    private Integer pageSize;
    
    // getter/setter
    public String getEntityClass() { return entityClass; }
    public void setEntityClass(String entityClass) { this.entityClass = entityClass; }
    
    public List<QueryConditionRequest> getConditions() { return conditions; }
    public void setConditions(List<QueryConditionRequest> conditions) { this.conditions = conditions; }
    
    public List<OrderByRequest> getOrderBys() { return orderBys; }
    public void setOrderBys(List<OrderByRequest> orderBys) { this.orderBys = orderBys; }
    
    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }
    
    public Integer getPageSize() { return pageSize; }
    public void setPageSize(Integer pageSize) { this.pageSize = pageSize; }
}