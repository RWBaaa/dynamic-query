package com.query.dynamicquery.autoconfigure;

import com.query.dynamicquery.core.DynamicSqlBuilder;
import com.query.dynamicquery.mapper.DynamicQuerySqlProvider;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;

@Configuration
public class DynamicQueryAutoConfiguration {
    
    private final DynamicSqlBuilder dynamicSqlBuilder;
    
    public DynamicQueryAutoConfiguration(DynamicSqlBuilder dynamicSqlBuilder) {
        this.dynamicSqlBuilder = dynamicSqlBuilder;
    }
    
    @PostConstruct
    public void init() {
        DynamicQuerySqlProvider.setSqlBuilder(dynamicSqlBuilder);
    }
}