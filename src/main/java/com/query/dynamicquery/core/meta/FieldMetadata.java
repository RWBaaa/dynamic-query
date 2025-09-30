package com.query.dynamicquery.core.meta;

import com.query.dynamicquery.enums.FieldType;
import com.query.dynamicquery.enums.Operator;
import lombok.Data;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
public class FieldMetadata {
    private String fieldName;
    private String columnName;
    private FieldType fieldType;
    private List<Operator> supportedOperators;
    private boolean fuzzy;
}