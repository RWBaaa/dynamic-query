package com.query.dynamicquery.core.meta;

import java.util.HashMap;
import java.util.Map;

// 增强的实体元数据
public class EnhancedEntityMetadata {
    private EntityMetadata basicMetadata;
    private Map<String, EnhancedFieldMetadata> enhancedFieldMetadataMap = new HashMap<>();
    
    public EnhancedEntityMetadata(EntityMetadata basicMetadata) {
        this.basicMetadata = basicMetadata;
    }
    
    // Getters and Setters
    public EntityMetadata getBasicMetadata() { return basicMetadata; }
    public Map<String, EnhancedFieldMetadata> getEnhancedFieldMetadataMap() { return enhancedFieldMetadataMap; }
    public void setEnhancedFieldMetadataMap(Map<String, EnhancedFieldMetadata> enhancedFieldMetadataMap) {
        this.enhancedFieldMetadataMap = enhancedFieldMetadataMap;
    }
    
    // 委托方法
    public String getTableName() { return basicMetadata.getTableName(); }
    public String getPrimaryKey() { return basicMetadata.getPrimaryKey(); }
    public Class<?> getEntityClass() { return basicMetadata.getEntityClass(); }
}