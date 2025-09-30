package com.query.dynamicquery.service;

import com.query.dynamicquery.core.MetadataRegistry;
import com.query.dynamicquery.core.meta.EntityMetadata;
import com.query.dynamicquery.core.meta.FieldMetadata;
import com.query.dynamicquery.enums.Operator;
import com.query.dynamicquery.model.DynamicQuery;
import com.query.dynamicquery.model.OrderBy;
import com.query.dynamicquery.model.PageResult;
import com.query.dynamicquery.model.QueryCondition;
import com.query.dynamicquery.view.QueryResult;
import com.query.dynamicquery.view.request.ZeroCodeQueryRequest;
import com.query.dynamicquery.model.QueryCondition;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ZeroCodeQueryService {
    
    private final DynamicQueryService dynamicQueryService;
    private final MetadataRegistry metadataRegistry;
    
    public QueryResult executeQuery(ZeroCodeQueryRequest request) {
        try {
            validateRequest(request);
            DynamicQuery dynamicQuery = buildDynamicQuery(request);
            
            List<Map<String, Object>> data;
            Long total = null;
            
            if (request.getPagination() != null && request.getConfig().isCountTotal()) {
                PageResult<Map<String, Object>> pageResult = 
                    dynamicQueryService.executePagedQuery(dynamicQuery);
                data = pageResult.getData();
                total = pageResult.getTotal();
            } else {
                data = dynamicQueryService.executeQuery(dynamicQuery);
                if (request.getConfig().isCountTotal()) {
                    total = (long) data.size();
                }
            }
            
            return buildSuccessResult(data, total, request);
            
        } catch (Exception e) {
            log.error("零编码查询执行失败", e);
            return buildErrorResult(e, request);
        }
    }
    
    private void validateRequest(ZeroCodeQueryRequest request) {
        if (request.getEntityClass() == null || request.getEntityClass().trim().isEmpty()) {
            throw new IllegalArgumentException("entityClass不能为空");
        }
        
        try {
            Class.forName(request.getEntityClass());
        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException("实体类不存在: " + request.getEntityClass());
        }
        
        if (request.getPagination() != null) {
            if (request.getPagination().getPage() < 1) {
                throw new IllegalArgumentException("页码必须大于0");
            }
            if (request.getPagination().getSize() < 1 || 
                request.getPagination().getSize() > 1000) {
                throw new IllegalArgumentException("每页大小必须在1-1000之间");
            }
        }
    }
    
    private DynamicQuery buildDynamicQuery(ZeroCodeQueryRequest request) {
        try {
            Class<?> entityClass = Class.forName(request.getEntityClass());
            EntityMetadata metadata = metadataRegistry.getMetadata(entityClass);
            DynamicQuery query = new DynamicQuery().entityClass(entityClass);
            
            processConditions(request, query, metadata);
            processOrders(request, query, metadata);
            processPagination(request, query);
            
            return query;
            
        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException("实体类不存在: " + request.getEntityClass());
        }
    }
    
    private void processConditions(ZeroCodeQueryRequest request, DynamicQuery query, EntityMetadata metadata) {
        for (QueryCondition condition : request.getConditions()) {
            QueryCondition modelCondition = convertToModelCondition(condition, metadata);
            query.where(modelCondition);
        }
        
        for (Map.Entry<String, Object> entry : request.getSimpleConditions().entrySet()) {
            String fieldName = entry.getKey();
            Object value = entry.getValue();
            
            FieldMetadata fieldMeta = metadata.getFieldMetadataMap().get(fieldName);
            if (fieldMeta != null && value != null) {
                Operator operator = inferOperator(fieldMeta, value);
                QueryCondition condition = new QueryCondition(fieldName, operator, value);
                query.where(condition);
            }
        }
    }
    
    private QueryCondition convertToModelCondition(QueryCondition condition, EntityMetadata metadata) {
        FieldMetadata fieldMeta = metadata.getFieldMetadataMap().get(condition.getField());
        if (fieldMeta == null) {
            throw new IllegalArgumentException("字段不存在: " + condition.getField());
        }

        try {
            // 修复点：假设 condition.getOperator() 返回的是 String 类型d
            Operator operator = condition.getOperator();
            QueryCondition modelCondition = new QueryCondition(
                    condition.getField(), operator, condition.getValue()
            );
            modelCondition.setLogicalOperator(condition.getLogicalOperator());
            modelCondition.setFieldType(fieldMeta.getFieldType());

            return modelCondition;

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("不支持的操作符: " + condition.getOperator());
        }
    }
    
    private Operator inferOperator(FieldMetadata fieldMeta, Object value) {
        if (value instanceof String) {
            String strValue = (String) value;
            if (strValue.startsWith("%") && strValue.endsWith("%")) {
                return Operator.CONTAINS;
            } else if (strValue.startsWith("%")) {
                return Operator.ENDS_WITH;
            } else if (strValue.endsWith("%")) {
                return Operator.STARTS_WITH;
            }
        }
        return Operator.EQUALS;
    }
    
    private void processOrders(ZeroCodeQueryRequest request, DynamicQuery query, EntityMetadata metadata) {
        for (OrderBy order : request.getOrders()) {
            FieldMetadata fieldMeta = metadata.getFieldMetadataMap().get(order.getField());
            if (fieldMeta == null) {
                throw new IllegalArgumentException("排序字段不存在: " + order.getField());
            }
            query.orderBy(order.getField(), order.isAscending());
        }
    }
    
    private void processPagination(ZeroCodeQueryRequest request, DynamicQuery query) {
        if (request.getPagination() != null) {
            query.page(request.getPagination().getPage(), request.getPagination().getSize());
        }
    }
    
    private QueryResult buildSuccessResult(List<Map<String, Object>> data, Long total, ZeroCodeQueryRequest request) {
        QueryResult result = new QueryResult();
        result.setSuccess(true);
        result.setData(data);
        result.setTotal(total);
        result.setTimestamp(new Date());
        
        if (request.getPagination() != null) {
            result.setPage(request.getPagination().getPage());
            result.setSize(request.getPagination().getSize());
            if (total != null) {
                result.setTotalPages((int) Math.ceil((double) total / request.getPagination().getSize()));
            }
        }
        
        return result;
    }
    
    private QueryResult buildErrorResult(Exception e, ZeroCodeQueryRequest request) {
        QueryResult result = new QueryResult();
        result.setSuccess(false);
        result.setError(e.getMessage());
        result.setTimestamp(new Date());
        
        if (request.getConfig().isDebug()) {
            Map<String, Object> debugInfo = new HashMap<>();
            debugInfo.put("exception", e.getClass().getName());
            debugInfo.put("message", e.getMessage());
            debugInfo.put("stackTrace", Arrays.stream(e.getStackTrace())
                .map(StackTraceElement::toString)
                .collect(Collectors.toList()));
            result.setDebugInfo(debugInfo);
        }
        
        return result;
    }
    
    public Map<String, Object> getEntityMetadata(String entityClass) {
        try {
            Class<?> clazz = Class.forName(entityClass);
            EntityMetadata metadata = metadataRegistry.getMetadata(clazz);
            
            Map<String, Object> result = new HashMap<>();
            result.put("entityClass", entityClass);
            result.put("tableName", metadata.getTableName());
            result.put("primaryKey", metadata.getPrimaryKey());
            
            List<Map<String, Object>> fields = new ArrayList<>();
            for (FieldMetadata fieldMeta : metadata.getFieldMetadataMap().values()) {
                Map<String, Object> fieldInfo = new HashMap<>();
                fieldInfo.put("fieldName", fieldMeta.getFieldName());
                fieldInfo.put("columnName", fieldMeta.getColumnName());
                fieldInfo.put("fieldType", fieldMeta.getFieldType());
                fieldInfo.put("supportedOperators", fieldMeta.getSupportedOperators()
                    .stream().map(Operator::name).collect(Collectors.toList()));
                fieldInfo.put("fuzzy", fieldMeta.isFuzzy());
                fields.add(fieldInfo);
            }
            
            result.put("fields", fields);
            result.put("supportedOperators", Operator.getAllOperatorCodes());
            
            return result;
            
        } catch (ClassNotFoundException e) {
            throw new IllegalArgumentException("实体类不存在: " + entityClass);
        }
    }
}