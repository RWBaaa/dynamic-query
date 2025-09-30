package com.query.dynamicquery.core;

import com.query.dynamicquery.core.meta.EntityMetadata;
import com.query.dynamicquery.core.meta.FieldMetadata;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Component
public class MetadataRegistry {
    private final Map<Class<?>, EntityMetadata> metadataMap = new ConcurrentHashMap<>();
    
    public EntityMetadata getMetadata(Class<?> entityClass) {
        return metadataMap.computeIfAbsent(entityClass, EntityMetadata::new);
    }
    
    public List<FieldMetadata> getQueryableFields(Class<?> entityClass) {
        EntityMetadata metadata = getMetadata(entityClass);
        return metadata.getFieldMetadataMap().values().stream()
                .collect(Collectors.toList());
    }
}