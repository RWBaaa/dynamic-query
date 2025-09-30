package com.query.dynamicquery.view.request;

import com.query.dynamicquery.enums.Operator;
import com.query.dynamicquery.model.OrderBy;
import com.query.dynamicquery.model.QueryCondition;
import com.query.dynamicquery.view.Pagination;
import com.query.dynamicquery.view.QueryConfig;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@Accessors(chain = true)
public class ZeroCodeQueryRequest {
    private String entityClass;
    private List<QueryCondition> conditions = new ArrayList<>();
    private List<OrderBy> orders = new ArrayList<>();
    private Pagination pagination;
    private QueryConfig config = new QueryConfig();
    private Map<String, Object> simpleConditions = new HashMap<>();
    
    public ZeroCodeQueryRequest() {}
    
    public ZeroCodeQueryRequest(String entityClass) {
        this.entityClass = entityClass;
    }
    
    public ZeroCodeQueryRequest condition(String field, String operator, Object value) {
        this.conditions.add(new QueryCondition(field, Operator.valueOf(operator), value));
        return this;
    }
    
    public ZeroCodeQueryRequest condition(String field, Operator operator, Object value, String logicalOperator) {
        this.conditions.add(new QueryCondition(field, operator, value, logicalOperator));
        return this;
    }
    
    public ZeroCodeQueryRequest orderBy(String field, boolean ascending) {
        this.orders.add(new OrderBy(field, ascending));
        return this;
    }
    
    public ZeroCodeQueryRequest page(int page, int size) {
        this.pagination = new Pagination(page, size);
        return this;
    }
}