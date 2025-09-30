package com.query.dynamicquery.annotation;

import com.query.dynamicquery.enums.FieldType;
import com.query.dynamicquery.enums.Operator;

import java.lang.annotation.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface QueryField {
    String column() default "";
    FieldType type() default FieldType.STRING;
    Operator[] operators() default {};
    boolean fuzzy() default true;
}