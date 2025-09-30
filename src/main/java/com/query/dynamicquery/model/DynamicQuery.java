package com.query.dynamicquery.model;

import com.query.dynamicquery.core.SqlBuildContext;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Accessors(chain = true)
public class DynamicQuery {
    private List<QueryCondition> conditions = new ArrayList<>();
    private List<OrderBy> orderBys = new ArrayList<>();
    private Integer page;
    private Integer pageSize;
    private Class<?> entityClass;
    private Map<String, Object> parameterMap = new HashMap<>();
    private SqlBuildContext sqlBuildContext = new SqlBuildContext();
    
    public DynamicQuery where(QueryCondition condition) {
        this.conditions.add(condition);
        return this;
    }
    
    public DynamicQuery and(QueryCondition condition) {
        condition.setLogicalOperator("AND");
        this.conditions.add(condition);
        return this;
    }
    
    public DynamicQuery or(QueryCondition condition) {
        condition.setLogicalOperator("OR");
        this.conditions.add(condition);
        return this;
    }
    
    public DynamicQuery orderBy(String field) {
        this.orderBys.add(new OrderBy(field));
        return this;
    }
    
    public DynamicQuery orderBy(String field, boolean ascending) {
        this.orderBys.add(new OrderBy(field, ascending));
        return this;
    }
    
    public DynamicQuery page(int page, int pageSize) {
        this.page = page;
        this.pageSize = pageSize;
        return this;
    }
    
    public DynamicQuery entityClass(Class<?> entityClass) {
        this.entityClass = entityClass;
        return this;
    }
}