package com.query.dynamicquery.service;

import com.query.dynamicquery.entity.User;
import com.query.dynamicquery.service.DynamicQueryService;
import com.query.dynamicquery.model.DynamicQuery;
import com.query.dynamicquery.model.ConditionBuilder;
import com.query.dynamicquery.model.PageResult;
import com.query.dynamicquery.enums.FieldType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final DynamicQueryService dynamicQueryService;
    
    public List<User> findActiveUsers() {
        DynamicQuery query = new DynamicQuery()
            .entityClass(User.class)
            .where(ConditionBuilder.field("status", FieldType.NUMBER).eq(1))
            .and(ConditionBuilder.field("deleted", FieldType.BOOLEAN).eq(false))
            .orderBy("createTime", false);
        
        return dynamicQueryService.executeQuery(query, User.class);
    }
    
    public PageResult<User> searchUsers(String keyword, int page, int size) {
        DynamicQuery query = new DynamicQuery()
            .entityClass(User.class)
            .where(ConditionBuilder.field("deleted", FieldType.BOOLEAN).eq(false));
        
        if (keyword != null && !keyword.isEmpty()) {
            query.and(ConditionBuilder.field("username", FieldType.STRING).contains(keyword))
                 .or(ConditionBuilder.field("email", FieldType.STRING).contains(keyword));
        }
        
        query.orderBy("createTime", false)
             .page(page, size);
        
        return dynamicQueryService.executePagedQuery(query, User.class);
    }
}