package com.query.dynamicquery.model;

import com.query.dynamicquery.enums.Operator;
import com.query.dynamicquery.enums.FieldType;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class QueryCondition {
    private String field;
    private Operator operator;
    private Object value;
    private Object secondValue;
    private String logicalOperator = "AND";
    private FieldType fieldType;
    
    public QueryCondition() {}
    
    public QueryCondition(String field, Operator operator, Object value) {
        this.field = field;
        this.operator = operator;
        this.value = value;
    }
    
    public QueryCondition(String field, Operator operator, Object value, Object secondValue) {
        this.field = field;
        this.operator = operator;
        this.value = value;
        this.secondValue = secondValue;
    }
}