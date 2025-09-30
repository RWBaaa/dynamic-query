package com.query.dynamicquery.view;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class QueryConfig {
    private boolean countTotal = true;
    private boolean returnMapResult = false;
    private String dateFormat = "yyyy-MM-dd HH:mm:ss";
    private Integer maxResults = 1000;
    private boolean debug = false;
}