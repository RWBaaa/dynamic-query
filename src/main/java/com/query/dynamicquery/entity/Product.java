package com.query.dynamicquery.entity;

import com.query.dynamicquery.annotation.QueryEntity;
import com.query.dynamicquery.annotation.QueryField;
import com.query.dynamicquery.enums.FieldType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@QueryEntity(table = "t_product")
public class Product {
    
    @QueryField(type = FieldType.NUMBER)
    private Long id;
    
    @QueryField(type = FieldType.STRING)
    private String name;
    
    @QueryField(type = FieldType.STRING)
    private String category;
    
    @QueryField(type = FieldType.NUMBER)
    private BigDecimal price;
    
    @QueryField(type = FieldType.NUMBER)
    private Integer stock;
    
    @QueryField(type = FieldType.BOOLEAN)
    private Boolean available;
    
    @QueryField(column = "create_time", type = FieldType.DATETIME)
    private Date createTime;
    
    @QueryField(column = "update_time", type = FieldType.DATETIME)
    private Date updateTime;
}