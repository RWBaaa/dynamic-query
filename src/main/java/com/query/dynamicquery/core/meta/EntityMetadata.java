package com.query.dynamicquery.core.meta;

import com.query.dynamicquery.annotation.QueryEntity;
import com.query.dynamicquery.annotation.QueryField;
import com.query.dynamicquery.enums.Operator;
import com.query.dynamicquery.model.QueryCondition;
import lombok.Data;

import java.lang.reflect.Field;
import java.util.*;

@Data
public class EntityMetadata {
    private Class<?> entityClass;
    private String tableName;
    private String primaryKey;
    private Map<String, FieldMetadata> fieldMetadataMap = new HashMap<>();
    
    public EntityMetadata(Class<?> entityClass) {
        this.entityClass = entityClass;
        parseEntityAnnotations();
    }
    
    private void parseEntityAnnotations() {
        QueryEntity entityAnnotation = entityClass.getAnnotation(QueryEntity.class);
        if (entityAnnotation != null) {
            this.tableName = entityAnnotation.table();
            this.primaryKey = entityAnnotation.primaryKey();
        } else {
            this.tableName = camelToUnderline(entityClass.getSimpleName());
            this.primaryKey = "id";
        }
        
        if (this.tableName.isEmpty()) {
            this.tableName = camelToUnderline(entityClass.getSimpleName());
        }
        
        Field[] fields = entityClass.getDeclaredFields();
        for (Field field : fields) {
            QueryField queryField = field.getAnnotation(QueryField.class);
            if (queryField != null) {
                String columnName = queryField.column().isEmpty() ? 
                    camelToUnderline(field.getName()) : queryField.column();
                
                List<Operator> operators = Arrays.asList(queryField.operators());
                if (operators.isEmpty()) {
                    operators = Operator.getSupportedOperators(queryField.type());
                }
                
                FieldMetadata fieldMeta = new FieldMetadata(
                    field.getName(), columnName, queryField.type(), 
                    operators, queryField.fuzzy()
                );
                
                fieldMetadataMap.put(field.getName(), fieldMeta);
            }
        }
    }
    
    private String camelToUnderline(String camelCase) {
        return camelCase.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }
    
    public void validateCondition(QueryCondition condition) {
        FieldMetadata fieldMeta = fieldMetadataMap.get(condition.getField());
        if (fieldMeta == null) {
            throw new IllegalArgumentException("字段不存在: " + condition.getField());
        }
        
        if (!fieldMeta.getSupportedOperators().contains(condition.getOperator())) {
            throw new IllegalArgumentException(
                "字段 " + condition.getField() + " 不支持操作符: " + condition.getOperator());
        }
        
        condition.setFieldType(fieldMeta.getFieldType());
    }
}