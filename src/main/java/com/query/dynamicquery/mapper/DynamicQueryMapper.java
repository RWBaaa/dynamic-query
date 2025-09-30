package com.query.dynamicquery.mapper;

import com.query.dynamicquery.model.DynamicQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import java.util.List;
import java.util.Map;

@Mapper
public interface DynamicQueryMapper {
    
    @SelectProvider(type = DynamicQuerySqlProvider.class, method = "buildSelectSql")
    List<Map<String, Object>> selectByDynamicQuery(@Param("query") DynamicQuery query, @Param("parameters") Map<String, Object> parameters);
    
    @SelectProvider(type = DynamicQuerySqlProvider.class, method = "buildCountSql")
    Long countByDynamicQuery(@Param("query") DynamicQuery query, @Param("parameters") Map<String, Object> parameters);
}