package com.query.dynamicquery.core;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class SqlBuildContext {
    private final Map<String, Object> parameterMap = new HashMap<>();
    private int parameterIndex = 0;
    
    public String generateParameterName() {
        return "dyn_condition_" + (parameterIndex++);
    }
    
    public void addParameter(String name, Object value) {
        parameterMap.put(name, value);
    }
}