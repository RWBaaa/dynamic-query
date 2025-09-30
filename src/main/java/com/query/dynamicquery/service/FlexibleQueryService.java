package com.query.dynamicquery.service;

import com.query.dynamicquery.core.DynamicQueryBuilder;
import com.query.dynamicquery.entity.User;
import com.query.dynamicquery.enums.FieldType;
import com.query.dynamicquery.enums.Operator;
import com.query.dynamicquery.model.ConditionBuilder;
import com.query.dynamicquery.model.QueryCondition;
import com.query.dynamicquery.model.SearchCondition;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FlexibleQueryService {
    
    @Autowired
    private DynamicQueryBuilder queryBuilder;
    
    @Autowired
    private DynamicQueryService dynamicQueryService;
    
    /**
     * 灵活的条件构建 - 用户搜索
     */
    public List<User> flexibleUserSearch(String username, String email, Integer minAge,
                                         Integer maxAge, Integer status, Date startDate, Date endDate) {
        
        DynamicQueryBuilder.QueryBuilder builder = queryBuilder.forEntity(User.class);
        
        builder.conditionIf(username != null && !username.isEmpty(), 
                ConditionBuilder.field("username", FieldType.STRING).contains(username))
               
               .conditionIf(email != null && !email.isEmpty(),
                ConditionBuilder.field("email", FieldType.STRING).contains(email))
               
               .conditionIfNotNull(minAge, 
                age -> ConditionBuilder.field("age", FieldType.NUMBER).greaterThanEquals(age))
               
               .conditionIfNotNull(maxAge,
                age -> ConditionBuilder.field("age", FieldType.NUMBER).lessThanEquals(age))
               
               .conditionIfNotNull(status,
                s -> ConditionBuilder.field("status", FieldType.NUMBER).eq(s))
               
               .conditionIfNotNull(startDate,
                date -> ConditionBuilder.field("createTime", FieldType.DATETIME).greaterThanEquals(date))
               
               .conditionIfNotNull(endDate,
                date -> ConditionBuilder.field("createTime", FieldType.DATETIME).lessThanEquals(date))
               
               .orderBy("createTime", false);
        
        return dynamicQueryService.executeQuery(builder.build(), User.class);
    }
    
    /**
     * 批量条件构建
     */
    public List<User> batchConditionSearch(List<SearchCondition> conditions) {
        DynamicQueryBuilder.QueryBuilder builder = queryBuilder.forEntity(User.class);
        
        for (SearchCondition condition : conditions) {
            if (condition.isValid()) {
                QueryCondition queryCondition = convertToQueryCondition(condition);
                builder.condition(queryCondition);
            }
        }
        
        return dynamicQueryService.executeQuery(builder.build(), User.class);
    }
    
    private QueryCondition convertToQueryCondition(SearchCondition condition) {
        FieldType fieldType = FieldType.valueOf(condition.getFieldType().toUpperCase());
        Operator operator = Operator.valueOf(condition.getOperator().toUpperCase());
        
        return new QueryCondition(condition.getField(), operator, condition.getValue());
    }
}
