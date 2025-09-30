package com.query.dynamicquery.controller;

import com.query.dynamicquery.service.ZeroCodeQueryService;
import com.query.dynamicquery.view.QueryResult;
import com.query.dynamicquery.view.request.ZeroCodeQueryRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/zero-code")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ZeroCodeQueryController {
    
    private final ZeroCodeQueryService zeroCodeQueryService;
    
    @PostMapping("/query")
    public ResponseEntity<QueryResult> query(@RequestBody ZeroCodeQueryRequest request) {
        QueryResult result = zeroCodeQueryService.executeQuery(request);
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/metadata/{entityClass}")
    public ResponseEntity<?> getEntityMetadata(@PathVariable String entityClass) {
        try {
            Map<String, Object> metadata = zeroCodeQueryService.getEntityMetadata(entityClass);
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("data", metadata);
            result.put("timestamp", new java.util.Date());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("error", e.getMessage());
            result.put("timestamp", new java.util.Date());
            return ResponseEntity.badRequest().body(result);
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("service", "Zero-Code Dynamic Query");
        result.put("timestamp", new java.util.Date());
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/docs")
    public ResponseEntity<Map<String, Object>> getApiDocs() {
        Map<String, Object> docs = new HashMap<>();
        docs.put("service", "零编码动态查询服务");
        docs.put("version", "2.0.0");
        docs.put("description", "提供完全基于JSON的动态查询能力，无需前端编码");
        
        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("POST /api/zero-code/query", "通用查询接口");
        endpoints.put("GET /api/zero-code/metadata/{entityClass}", "获取实体元数据");
        endpoints.put("GET /api/zero-code/health", "健康检查");
        
        docs.put("endpoints", endpoints);
        
        Map<String, String> examples = new HashMap<>();
        examples.put("通用查询示例", 
            "curl -X POST http://localhost:8080/api/zero-code/query \\\n" +
            "  -H \"Content-Type: application/json\" \\\n" +
            "  -d '{\n" +
            "    \"entityClass\": \"com.example.User\",\n" +
            "    \"conditions\": [\n" +
            "      {\"field\": \"username\", \"operator\": \"CONTAINS\", \"value\": \"admin\"},\n" +
            "      {\"field\": \"age\", \"operator\": \"GREATER_THAN\", \"value\": 18}\n" +
            "    ],\n" +
            "    \"pagination\": {\"page\": 1, \"size\": 20}\n" +
            "  }'");
        
        docs.put("examples", examples);
        
        return ResponseEntity.ok(docs);
    }
}