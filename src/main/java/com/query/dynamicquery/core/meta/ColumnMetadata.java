package com.query.dynamicquery.core.meta;

// 数据库列元数据
public class ColumnMetadata {
    private String columnName;
    private int dataType;
    private String typeName;
    private Integer columnSize;
    private Integer decimalDigits;
    private boolean nullable;
    
    // Getters and Setters
    public String getColumnName() { return columnName; }
    public void setColumnName(String columnName) { this.columnName = columnName; }
    
    public int getDataType() { return dataType; }
    public void setDataType(int dataType) { this.dataType = dataType; }
    
    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }
    
    public Integer getColumnSize() { return columnSize; }
    public void setColumnSize(Integer columnSize) { this.columnSize = columnSize; }
    
    public Integer getDecimalDigits() { return decimalDigits; }
    public void setDecimalDigits(Integer decimalDigits) { this.decimalDigits = decimalDigits; }
    
    public boolean isNullable() { return nullable; }
    public void setNullable(boolean nullable) { this.nullable = nullable; }
}