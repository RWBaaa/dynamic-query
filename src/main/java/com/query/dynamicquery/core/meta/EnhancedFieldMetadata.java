package com.query.dynamicquery.core.meta;

import com.query.dynamicquery.core.ValidationRule;
import com.query.dynamicquery.enums.FieldType;
import com.query.dynamicquery.enums.Operator;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 增强的字段元数据
@Data
@AllArgsConstructor
public class EnhancedFieldMetadata {
    private String fieldName;
    private String columnName;
    private FieldType fieldType;
    private List<Operator> supportedOperators;
    private boolean fuzzy;
    
    // 新增字段：提供更精确的类型信息
    private String javaType;        // Java类型全限定名
    private String jdbcType;        // JDBC类型
    private String dbColumnType;    // 数据库列类型
    private Integer columnSize;     // 列长度/精度
    private Integer decimalDigits;  // 小数位数
    
    // 新增字段：验证规则和UI提示
    private List<ValidationRule> validationRules;
    private String inputHint;       // 输入提示
    private String formatPattern;   // 格式模式（日期、数字等）
    private List<String> allowedValues; // 允许的值列表（枚举）
    
    // 新增字段：UI渲染信息
    private String inputType;       // HTML input类型
    private String componentType;   // 前端组件类型
    private Map<String, Object> uiConfig; // UI配置
    
    // 构造方法、getters、setters
    public EnhancedFieldMetadata(String fieldName, String columnName, FieldType fieldType,
                                List<Operator> supportedOperators, boolean fuzzy) {
        this.fieldName = fieldName;
        this.columnName = columnName;
        this.fieldType = fieldType;
        this.supportedOperators = supportedOperators;
        this.fuzzy = fuzzy;
        this.validationRules = new ArrayList<>();
        this.uiConfig = new HashMap<>();
    }
    
    // Getters and Setters
    public String getJavaType() { return javaType; }
    public void setJavaType(String javaType) { this.javaType = javaType; }
    
    public String getJdbcType() { return jdbcType; }
    public void setJdbcType(String jdbcType) { this.jdbcType = jdbcType; }
    
    public String getDbColumnType() { return dbColumnType; }
    public void setDbColumnType(String dbColumnType) { this.dbColumnType = dbColumnType; }
    
    public Integer getColumnSize() { return columnSize; }
    public void setColumnSize(Integer columnSize) { this.columnSize = columnSize; }
    
    public Integer getDecimalDigits() { return decimalDigits; }
    public void setDecimalDigits(Integer decimalDigits) { this.decimalDigits = decimalDigits; }
    
    public List<ValidationRule> getValidationRules() { return validationRules; }
    public void setValidationRules(List<ValidationRule> validationRules) { this.validationRules = validationRules; }
    
    public String getInputHint() { return inputHint; }
    public void setInputHint(String inputHint) { this.inputHint = inputHint; }
    
    public String getFormatPattern() { return formatPattern; }
    public void setFormatPattern(String formatPattern) { this.formatPattern = formatPattern; }
    
    public List<String> getAllowedValues() { return allowedValues; }
    public void setAllowedValues(List<String> allowedValues) { this.allowedValues = allowedValues; }
    
    public String getInputType() { return inputType; }
    public void setInputType(String inputType) { this.inputType = inputType; }
    
    public String getComponentType() { return componentType; }
    public void setComponentType(String componentType) { this.componentType = componentType; }
    
    public Map<String, Object> getUiConfig() { return uiConfig; }
    public void setUiConfig(Map<String, Object> uiConfig) { this.uiConfig = uiConfig; }
}