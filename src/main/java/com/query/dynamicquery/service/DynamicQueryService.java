package com.query.dynamicquery.service;

import com.query.dynamicquery.core.MetadataRegistry;
import com.query.dynamicquery.core.meta.FieldMetadata;
import com.query.dynamicquery.mapper.DynamicQueryMapper;
import com.query.dynamicquery.model.DynamicQuery;
import com.query.dynamicquery.model.PageResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class DynamicQueryService {
    
    private final DynamicQueryMapper dynamicQueryMapper;
    private final MetadataRegistry metadataRegistry;
    
    public List<Map<String, Object>> executeQuery(DynamicQuery query) {
        return dynamicQueryMapper.selectByDynamicQuery(query,query.getParameterMap());
    }
    
    public PageResult<Map<String, Object>> executePagedQuery(DynamicQuery query) {
        List<Map<String, Object>> data = dynamicQueryMapper.selectByDynamicQuery(query,query.getSqlBuildContext().getParameterMap());
        Long total = dynamicQueryMapper.countByDynamicQuery(query,query.getSqlBuildContext().getParameterMap());
        
        return new PageResult<>(data, total, query.getPage(), query.getPageSize());
    }
    
    @SuppressWarnings("unchecked")
    public <T> List<T> executeQuery(DynamicQuery query, Class<T> resultType) {
        query.entityClass(resultType);
        return (List<T>) dynamicQueryMapper.selectByDynamicQuery(query,query.getSqlBuildContext().getParameterMap());
    }
    
    @SuppressWarnings("unchecked")
    public <T> PageResult<T> executePagedQuery(DynamicQuery query, Class<T> resultType) {
        query.entityClass(resultType);
        List<T> data = (List<T>) dynamicQueryMapper.selectByDynamicQuery(query,query.getSqlBuildContext().getParameterMap());
        Long total = dynamicQueryMapper.countByDynamicQuery(query,query.getSqlBuildContext().getParameterMap());
        
        return new PageResult<>(data, total, query.getPage(), query.getPageSize());
    }
    
    public List<FieldMetadata> getQueryableFields(Class<?> entityClass) {
        return metadataRegistry.getQueryableFields(entityClass);
    }
}