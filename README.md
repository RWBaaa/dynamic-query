# 健康检查
curl -X GET "http://localhost:8080/api/zero-code/health"

# 获取API文档
curl -X GET "http://localhost:8080/api/zero-code/docs"

# 获取实体元数据
curl -X GET "http://localhost:8080/api/zero-code/metadata/com.example.User"

# 执行查询
curl -X POST http://localhost:8080/api/zero-code/query \
-H "Content-Type: application/json" \
-d '{
"entityClass": "com.example.User",
"conditions": [
{
"field": "username",
"operator": "CONTAINS",
"value": "admin"
},
{
"field": "status",
"operator": "EQUALS",
"value": 1,
"logicalOperator": "AND"
}
],
"orders": [
{
"field": "createTime",
"ascending": false
}
],
"pagination": {
"page": 1,
"size": 20
}
}'