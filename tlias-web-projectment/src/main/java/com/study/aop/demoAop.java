package com.study.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Order(1)
@Slf4j
//@Aspect//标识这是一个AOP类
@Component
public class demoAop {
    @Around("execution(* com.study.service.impl.*.*(..))")//指定是哪个包下的原始方法
    public Object pointcut1(ProceedingJoinPoint psj) throws Throwable {
        //1.获取当前时间戳
        Long begin = System.currentTimeMillis();
        //2.原始方法执行
        Object result = psj.proceed();
        //3.获取当前时间戳
        Long end = System.currentTimeMillis();
        //4.计算耗时
        Long time = end - begin;
        log.info("方法{}耗时：{}ms",psj.getSignature(),time);
        return result;
    }
}
