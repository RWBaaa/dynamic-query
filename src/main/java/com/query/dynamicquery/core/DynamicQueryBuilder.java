package com.query.dynamicquery.core;

import com.query.dynamicquery.model.DynamicQuery;
import com.query.dynamicquery.model.QueryCondition;
import com.query.dynamicquery.service.DynamicQueryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.function.Function;

// 增强的查询构建工具类
@Component
public class DynamicQueryBuilder {
    
    @Autowired
    private DynamicQueryService dynamicQueryService;
    
    /**
     * 构建动态查询 - 基础方法
     */
    public DynamicQuery buildQuery(Class<?> entityClass) {
        return new DynamicQuery().entityClass(entityClass);
    }
    
    /**
     * 可变参数构建方法 - 适用于固定条件模式
     */
    public DynamicQuery buildQuery(Class<?> entityClass, QueryCondition... conditions) {
        DynamicQuery query = new DynamicQuery().entityClass(entityClass);
        for (QueryCondition condition : conditions) {
            query.where(condition);
        }
        return query;
    }
    
    /**
     * 链式条件构建
     */
    public QueryBuilder forEntity(Class<?> entityClass) {
        return new QueryBuilder(entityClass);
    }
    
    /**
     * 链式构建器
     */
    public static class QueryBuilder {
        private final DynamicQuery query;
        
        public QueryBuilder(Class<?> entityClass) {
            this.query = new DynamicQuery().entityClass(entityClass);
        }
        
        public QueryBuilder condition(QueryCondition condition) {
            query.where(condition);
            return this;
        }
        
        public QueryBuilder conditionIf(boolean predicate, QueryCondition condition) {
            if (predicate) {
                query.where(condition);
            }
            return this;
        }
        
        public QueryBuilder conditionIfNotNull(Object value, Function<Object, QueryCondition> conditionSupplier) {
            if (value != null) {
                query.where(conditionSupplier.apply(value));
            }
            return this;
        }
        
        public QueryBuilder orderBy(String field, boolean ascending) {
            query.orderBy(field, ascending);
            return this;
        }
        
        public QueryBuilder page(int page, int size) {
            query.page(page, size);
            return this;
        }
        
        public DynamicQuery build() {
            return query;
        }
    }
}