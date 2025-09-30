package com.query.dynamicquery.mapper;

import com.query.dynamicquery.core.DynamicSqlBuilder;
import com.query.dynamicquery.model.DynamicQuery;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.builder.annotation.ProviderContext;

public class DynamicQuerySqlProvider {
    
    private static DynamicSqlBuilder sqlBuilder;
    
    public static void setSqlBuilder(DynamicSqlBuilder builder) {
        sqlBuilder = builder;
    }
    
    public static String buildSelectSql(@Param("query") DynamicQuery query, ProviderContext context) {
        return sqlBuilder.buildSelectSql(query);
    }
    
    public static String buildCountSql(@Param("query") DynamicQuery query, ProviderContext context) {
        return sqlBuilder.buildCountSql(query);
    }
}