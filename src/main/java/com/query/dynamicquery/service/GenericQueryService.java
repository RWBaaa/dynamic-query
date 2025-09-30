package com.query.dynamicquery.service;

import com.query.dynamicquery.enums.Operator;
import com.query.dynamicquery.model.DynamicQuery;
import com.query.dynamicquery.model.PageResult;
import com.query.dynamicquery.model.QueryCondition;
import com.query.dynamicquery.model.param.OrderParam;
import com.query.dynamicquery.model.param.QueryParam;
import com.query.dynamicquery.view.request.GenericQueryRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GenericQueryService {
    
    @Autowired
    private DynamicQueryService dynamicQueryService;
    
    /**
     * 处理通用查询请求
     */
    public List<Map<String, Object>> executeGenericQuery(GenericQueryRequest request) {
        try {
            Class<?> entityClass = Class.forName(request.getEntityClass());
            DynamicQuery query = convertToDynamicQuery(request, entityClass);
            return dynamicQueryService.executeQuery(query);
        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException("实体类不存在: " + request.getEntityClass());
        }
    }
    
    /**
     * 处理通用分页查询请求
     */
    public PageResult<Map<String, Object>> executeGenericPagedQuery(GenericQueryRequest request) {
        try {
            Class<?> entityClass = Class.forName(request.getEntityClass());
            DynamicQuery query = convertToDynamicQuery(request, entityClass);
            return dynamicQueryService.executePagedQuery(query);
        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException("实体类不存在: " + request.getEntityClass());
        }
    }
    
    /**
     * 转换为DynamicQuery
     */
    private DynamicQuery convertToDynamicQuery(GenericQueryRequest request, Class<?> entityClass) {
        DynamicQuery query = new DynamicQuery().entityClass(entityClass);
        
        // 添加查询条件
        for (QueryParam param : request.getConditions()) {
            Operator operator = Operator.valueOf(param.getOperator().toUpperCase());
            QueryCondition condition = new QueryCondition(param.getField(), operator, param.getValue());
            condition.setLogicalOperator(param.getLogicalOperator());
            query.where(condition);
        }
        
        // 添加排序
        for (OrderParam order : request.getOrders()) {
            query.orderBy(order.getField(), order.isAscending());
        }
        
        // 添加分页
        if (request.getPage() != null) {
            query.page(request.getPage().getPage(), request.getPage().getSize());
        }
        
        return query;
    }
}