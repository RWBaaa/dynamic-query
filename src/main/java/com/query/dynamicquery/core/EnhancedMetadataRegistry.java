package com.query.dynamicquery.core;

import com.query.dynamicquery.core.meta.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// 增强的元数据注册中心
@Service
public class EnhancedMetadataRegistry {
    
    @Autowired
    private DatabaseMetadataExtractor dbMetadataExtractor;
    
    private final Map<Class<?>, EntityMetadata> basicMetadataMap = new ConcurrentHashMap<>();
    private final Map<Class<?>, EnhancedEntityMetadata> enhancedMetadataMap = new ConcurrentHashMap<>();
    
    /**
     * 获取增强的实体元数据
     */
    public EnhancedEntityMetadata getEnhancedMetadata(Class<?> entityClass) {
        return enhancedMetadataMap.computeIfAbsent(entityClass, this::createEnhancedMetadata);
    }
    
    /**
     * 创建增强的元数据
     */
    private EnhancedEntityMetadata createEnhancedMetadata(Class<?> entityClass) {
        EntityMetadata basicMetadata = basicMetadataMap.computeIfAbsent(
            entityClass, EntityMetadata::new);
        
        EnhancedEntityMetadata enhancedMetadata = new EnhancedEntityMetadata(basicMetadata);
        
        // 提取数据库元数据
        String tableName = basicMetadata.getTableName();
        Map<String, ColumnMetadata> dbMetadata = dbMetadataExtractor.extractTableMetadata(tableName);
        
        // 增强字段元数据
        Map<String, EnhancedFieldMetadata> enhancedFields = new HashMap<>();
        for (FieldMetadata basicField : basicMetadata.getFieldMetadataMap().values()) {
            ColumnMetadata dbColumnMeta = dbMetadata.get(basicField.getColumnName());
            if (dbColumnMeta != null) {
                EnhancedFieldMetadata enhancedField = dbMetadataExtractor.enhanceFieldMetadata(
                    basicField, dbColumnMeta);
                enhancedFields.put(basicField.getFieldName(), enhancedField);
            } else {
                // 如果数据库中没有对应列，使用基本元数据
                EnhancedFieldMetadata enhancedField = new EnhancedFieldMetadata(
                    basicField.getFieldName(),
                    basicField.getColumnName(),
                    basicField.getFieldType(),
                    basicField.getSupportedOperators(),
                    basicField.isFuzzy()
                );
                enhancedFields.put(basicField.getFieldName(), enhancedField);
            }
        }
        
        enhancedMetadata.setEnhancedFieldMetadataMap(enhancedFields);
        return enhancedMetadata;
    }
    
    /**
     * 获取增强的字段列表
     */
    public List<EnhancedFieldMetadata> getEnhancedQueryableFields(Class<?> entityClass) {
        EnhancedEntityMetadata metadata = getEnhancedMetadata(entityClass);
        return new ArrayList<>(metadata.getEnhancedFieldMetadataMap().values());
    }
}