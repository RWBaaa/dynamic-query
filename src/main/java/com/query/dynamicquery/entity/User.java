package com.query.dynamicquery.entity;

import com.query.dynamicquery.annotation.QueryEntity;
import com.query.dynamicquery.annotation.QueryField;
import com.query.dynamicquery.enums.FieldType;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

@Data
@Accessors(chain = true)
@QueryEntity(table = "ws_user")
public class User {
    
    @QueryField(type = FieldType.NUMBER)
    private Long id;
    
    @QueryField(column = "user_name", type = FieldType.STRING)
    private String username;
    
    @QueryField(type = FieldType.STRING)
    private String email;
    
    @QueryField(type = FieldType.NUMBER)
    private Integer age;
    
    @QueryField(type = FieldType.NUMBER)
    private Integer status;
    
    @QueryField(column = "create_time", type = FieldType.DATETIME)
    private Date createTime;
    
    @QueryField(type = FieldType.BOOLEAN)
    private Boolean deleted;
}