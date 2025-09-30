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
@QueryEntity(table = "t_order")
public class Order {
    
    @QueryField(type = FieldType.NUMBER)
    private Long id;
    
    @QueryField(column = "order_no", type = FieldType.STRING)
    private String orderNo;
    
    @QueryField(column = "user_id", type = FieldType.NUMBER)
    private Long userId;
    
    @QueryField(column = "order_amount", type = FieldType.NUMBER)
    private BigDecimal amount;
    
    @QueryField(column = "order_status", type = FieldType.NUMBER)
    private Integer status;
    
    @QueryField(column = "create_time", type = FieldType.DATETIME)
    private Date createTime;
    
    @QueryField(column = "pay_time", type = FieldType.DATETIME)
    private Date payTime;
    
    @QueryField(column = "product_id", type = FieldType.NUMBER)
    private Long productId;
    
    @QueryField(column = "product_count", type = FieldType.NUMBER)
    private Integer productCount;
}