package com.query.dynamicquery.core;

import com.query.dynamicquery.core.meta.EntityMetadata;
import com.query.dynamicquery.core.meta.FieldMetadata;
import com.query.dynamicquery.enums.Operator;
import com.query.dynamicquery.model.DynamicQuery;
import com.query.dynamicquery.model.OrderBy;
import com.query.dynamicquery.model.QueryCondition;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class DynamicSqlBuilder {
    
    private final MetadataRegistry metadataRegistry;
    
    public String buildSelectSql(DynamicQuery query) {
        EntityMetadata metadata = metadataRegistry.getMetadata(query.getEntityClass());
        SqlBuildContext context = query.getSqlBuildContext();
        
        StringBuilder sql = new StringBuilder("SELECT * FROM ");
        sql.append(metadata.getTableName());
        
        String whereClause = buildWhereClause(query, metadata, context);
        if (!whereClause.isEmpty()) {
            sql.append(" WHERE ").append(whereClause);
        }
        
        String orderByClause = buildOrderByClause(query, metadata);
        if (!orderByClause.isEmpty()) {
            sql.append(" ORDER BY ").append(orderByClause);
        }
        
        if (query.getPage() != null && query.getPageSize() != null) {
            sql.append(" LIMIT ").append(query.getPageSize())
               .append(" OFFSET ").append((query.getPage() - 1) * query.getPageSize());
        }
        
        return sql.toString();
    }
    
    public String buildCountSql(DynamicQuery query) {
        EntityMetadata metadata = metadataRegistry.getMetadata(query.getEntityClass());
        SqlBuildContext context = new SqlBuildContext();
        
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM ");
        sql.append(metadata.getTableName());
        
        String whereClause = buildWhereClause(query, metadata, context);
        if (!whereClause.isEmpty()) {
            sql.append(" WHERE ").append(whereClause);
        }
        
        return sql.toString();
    }
    
    private String buildWhereClause(DynamicQuery query, EntityMetadata metadata, SqlBuildContext context) {
        if (query.getConditions().isEmpty()) {
            return "";
        }
        StringBuilder where = new StringBuilder();
        boolean firstCondition = true;

        for (QueryCondition condition : query.getConditions()) {
            metadata.validateCondition(condition);

            if (!firstCondition) {
                where.append(" ").append(condition.getLogicalOperator()).append(" ");
            }

            String conditionSql = buildConditionSql(condition, metadata, context);
            where.append(conditionSql);

            firstCondition = false;
        }

        return where.toString();
    }
    
    private String buildConditionSql(QueryCondition condition, EntityMetadata metadata, SqlBuildContext context) {
        FieldMetadata fieldMeta = metadata.getFieldMetadataMap().get(condition.getField());
        String columnName = fieldMeta.getColumnName();
        Operator operator = condition.getOperator();
        Object value = condition.getValue();
        Object secondValue = condition.getSecondValue();
        
        switch (operator) {
            case EQUALS:
            case NOT_EQUALS:
            case GREATER_THAN:
            case LESS_THAN:
            case GREATER_THAN_EQUALS:
            case LESS_THAN_EQUALS:
                String paramName = context.generateParameterName();
                context.addParameter(paramName, value);
                return columnName + " " + operator.getSymbol() + " #{parameters." + paramName + "}";
                
            case CONTAINS:

            case NOT_CONTAINS:
                paramName = context.generateParameterName();
                context.addParameter(paramName, "%" + value + "%");
                return columnName + " " + operator.getSymbol() + " #{parameters." + paramName + "}";
                
            case STARTS_WITH:
                paramName = context.generateParameterName();
                context.addParameter(paramName, value + "%");
                return columnName + " " + operator.getSymbol() + " #{parameters." + paramName + "}";
                
            case ENDS_WITH:
                paramName = context.generateParameterName();
                context.addParameter(paramName, "%" + value);
                return columnName + " " + operator.getSymbol() + " #{parameters." + paramName + "}";
                
            case IS_EMPTY:
                return "(" + columnName + " IS NULL OR " + columnName + " = '')";
                
            case IS_NOT_EMPTY:
                return "(" + columnName + " IS NOT NULL AND " + columnName + " != '')";
                
            case IN:
            case NOT_IN:
                if (value instanceof List) {
                    List<?> valueList = (List<?>) value;
                    StringBuilder inClause = new StringBuilder();
                    inClause.append(columnName).append(" ").append(operator.getSymbol()).append(" (");
                    
                    for (int i = 0; i < valueList.size(); i++) {
                        if (i > 0) inClause.append(", ");
                        paramName = context.generateParameterName();
                        context.addParameter(paramName, valueList.get(i));
                        inClause.append("#{parameters.").append(paramName).append("}");
                    }
                    
                    inClause.append(")");
                    return inClause.toString();
                }
                throw new IllegalArgumentException("IN操作符的值必须是List类型");
                
            case BETWEEN:
                if (value != null && secondValue != null) {
                    String paramName1 = context.generateParameterName();
                    String paramName2 = context.generateParameterName();
                    context.addParameter(paramName1, value);
                    context.addParameter(paramName2, secondValue);
                    return columnName + " BETWEEN #{parameters." + paramName1 + "} AND #{parameters." + paramName2 + "}";
                }
                throw new IllegalArgumentException("BETWEEN操作符需要两个值");
                
            default:
                throw new IllegalArgumentException("不支持的查询操作符: " + operator);
        }
    }
    
    private String buildOrderByClause(DynamicQuery query, EntityMetadata metadata) {
        if (query.getOrderBys().isEmpty()) {
            return "";
        }
        
        StringBuilder orderBy = new StringBuilder();
        for (int i = 0; i < query.getOrderBys().size(); i++) {
            if (i > 0) orderBy.append(", ");
            
            OrderBy order = query.getOrderBys().get(i);
            FieldMetadata fieldMeta = metadata.getFieldMetadataMap().get(order.getField());
            if (fieldMeta == null) {
                throw new IllegalArgumentException("排序字段不存在: " + order.getField());
            }
            
            orderBy.append(fieldMeta.getColumnName())
                   .append(order.isAscending() ? " ASC" : " DESC");
        }
        
        return orderBy.toString();
    }
    
    public Map<String, Object> getSqlParameters(DynamicQuery query) {
        EntityMetadata metadata = metadataRegistry.getMetadata(query.getEntityClass());
        SqlBuildContext context = new SqlBuildContext();
        
        buildSelectSql(query);
        
        return context.getParameterMap();
    }
}