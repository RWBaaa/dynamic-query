package com.query.dynamicquery.core;

import com.query.dynamicquery.core.meta.ColumnMetadata;
import com.query.dynamicquery.core.meta.EnhancedFieldMetadata;
import com.query.dynamicquery.core.meta.FieldMetadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// 数据库元数据提取服务
@Service
public class DatabaseMetadataExtractor {
    
    @Autowired
    private DataSource dataSource;
    
    /**
     * 提取数据库表的列信息
     */
    public Map<String, ColumnMetadata> extractTableMetadata(String tableName) {
        Map<String, ColumnMetadata> columnMetadata = new HashMap<>();
        
        try (Connection connection = dataSource.getConnection()) {
            DatabaseMetaData dbMetaData = connection.getMetaData();
            
            // 获取列信息
            ResultSet columns = dbMetaData.getColumns(
                connection.getCatalog(), null, tableName, "%");
            
            while (columns.next()) {
                ColumnMetadata meta = new ColumnMetadata();
                meta.setColumnName(columns.getString("COLUMN_NAME"));
                meta.setDataType(columns.getInt("DATA_TYPE"));
                meta.setTypeName(columns.getString("TYPE_NAME"));
                meta.setColumnSize(columns.getInt("COLUMN_SIZE"));
                meta.setDecimalDigits(columns.getInt("DECIMAL_DIGITS"));
                meta.setNullable(columns.getInt("NULLABLE") == DatabaseMetaData.columnNullable);
                
                columnMetadata.put(meta.getColumnName(), meta);
            }
            
        } catch (SQLException e) {
            throw new RuntimeException("提取数据库元数据失败: " + tableName, e);
        }
        
        return columnMetadata;
    }
    
    /**
     * 合并注解信息和数据库元数据
     */
    public EnhancedFieldMetadata enhanceFieldMetadata(
            FieldMetadata basicMeta,
            ColumnMetadata dbMeta) {
        
        EnhancedFieldMetadata enhancedMeta = new EnhancedFieldMetadata(
            basicMeta.getFieldName(),
            basicMeta.getColumnName(), 
            basicMeta.getFieldType(),
            basicMeta.getSupportedOperators(),
            basicMeta.isFuzzy()
        );
        
        // 设置数据库相关信息
        enhancedMeta.setDbColumnType(dbMeta.getTypeName());
        enhancedMeta.setColumnSize(dbMeta.getColumnSize());
        enhancedMeta.setDecimalDigits(dbMeta.getDecimalDigits());
        
        // 设置UI相关信息
        enhanceUiConfig(enhancedMeta, dbMeta);
        
        return enhancedMeta;
    }
    
    /**
     * 增强UI配置
     */
    private void enhanceUiConfig(EnhancedFieldMetadata enhancedMeta, ColumnMetadata dbMeta) {
        // 根据数据库类型推断UI配置
        switch (enhancedMeta.getFieldType()) {
            case NUMBER:
                enhancedMeta.setInputType("number");
                enhancedMeta.setComponentType("NumberInput");
                
                // 添加验证规则
                if (dbMeta.getColumnSize() != null) {
                    enhancedMeta.getValidationRules().add(
                        new ValidationRule("max", 
                            Math.pow(10, dbMeta.getColumnSize()) - 1,
                            "最大值不能超过 " + (Math.pow(10, dbMeta.getColumnSize()) - 1))
                    );
                }
                break;
                
            case STRING:
                enhancedMeta.setInputType("text");
                enhancedMeta.setComponentType("TextInput");
                
                if (dbMeta.getColumnSize() != null && dbMeta.getColumnSize() > 0) {
                    enhancedMeta.getValidationRules().add(
                        new ValidationRule("maxLength", dbMeta.getColumnSize(),
                            "长度不能超过 " + dbMeta.getColumnSize() + " 个字符")
                    );
                }
                break;
                
            case DATE:
                enhancedMeta.setInputType("date");
                enhancedMeta.setComponentType("DatePicker");
                enhancedMeta.setFormatPattern("yyyy-MM-dd");
                break;
                
            case DATETIME:
                enhancedMeta.setInputType("datetime-local");
                enhancedMeta.setComponentType("DateTimePicker");
                enhancedMeta.setFormatPattern("yyyy-MM-dd HH:mm:ss");
                break;
                
            case BOOLEAN:
                enhancedMeta.setInputType("checkbox");
                enhancedMeta.setComponentType("Checkbox");
                enhancedMeta.setAllowedValues(Arrays.asList("true", "false"));
                break;
        }
        
        // 设置通用的UI配置
        Map<String, Object> uiConfig = new HashMap<>();
        uiConfig.put("placeholder", "请输入" + enhancedMeta.getFieldName());
        uiConfig.put("clearable", true);
        enhancedMeta.setUiConfig(uiConfig);
    }
}

