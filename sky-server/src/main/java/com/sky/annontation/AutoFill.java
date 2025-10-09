package com.sky.annontation;

import com.sky.enumeration.OperationType;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/*
   *自定义注解，用于标识需要自动填充的字段
 */
@Target(ElementType.METHOD)//注解使用的位置
@Retention(RetentionPolicy.RUNTIME)//注解使用的生命周期
public @interface AutoFill {
    //数据库操作类型 UPDATE和 INSERT
    OperationType value();
}
