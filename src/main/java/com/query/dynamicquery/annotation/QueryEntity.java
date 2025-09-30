package com.query.dynamicquery.annotation;

import java.lang.annotation.*;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface QueryEntity {
    String table() default "";
    String primaryKey() default "id";
}