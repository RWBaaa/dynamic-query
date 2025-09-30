package com.query.dynamicquery.view.converter;


import com.query.dynamicquery.enums.Operator;
import com.query.dynamicquery.model.DynamicQuery;
import com.query.dynamicquery.model.QueryCondition;
import com.query.dynamicquery.view.request.DynamicQueryRequest;
import com.query.dynamicquery.view.request.OrderByRequest;
import com.query.dynamicquery.view.request.QueryConditionRequest;


public class DynamicQueryConverter {
    public static DynamicQuery convertToDynamicQuery(DynamicQueryRequest request, Class<?> entityClass) {
        DynamicQuery query = new DynamicQuery();
        query.entityClass(entityClass);

        if (request.getConditions() != null) {
            for (QueryConditionRequest conditionReq : request.getConditions()) {
                Operator operator;
                try {
                    operator = Operator.valueOf(conditionReq.getOperator().toUpperCase());
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("不支持的操作符: " + conditionReq.getOperator());
                }

                QueryCondition condition = new QueryCondition(
                    conditionReq.getField(),
                    operator,
                    conditionReq.getValue()
                );
                condition.setLogicalOperator(conditionReq.getLogicalOperator());
                query.where(condition);
            }
        }

        if (request.getOrderBys() != null) {
            for (OrderByRequest orderReq : request.getOrderBys()) {
                query.orderBy(orderReq.getField(), orderReq.isAscending());
            }
        }

        if (request.getPage() != null && request.getPageSize() != null) {
            query.page(request.getPage(), request.getPageSize());
        }

        return query;
    }
}