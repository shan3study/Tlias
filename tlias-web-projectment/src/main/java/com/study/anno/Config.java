package com.study.anno;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)//注解类型 只能在方法上使用
@Retention(RetentionPolicy.RUNTIME)//运行时生效
public @interface Config {
}
