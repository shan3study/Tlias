package com.study.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
//@Aspect
@Slf4j
public class MyAscept3 {

    @Before("execution(* com.study.service.impl.*.*(..))")
    public void before(JoinPoint joinPoint){
        log.info("before");

        //1.获取目标对象
        Object target = joinPoint.getTarget();
        log.info("目标对象：{}", target);

        //2.获取目标对象的类名
        String className = joinPoint.getTarget().getClass().getName();
        log.info("类名：{}", className);

        //2.获取目标对象的方法名
        String methodName = joinPoint.getSignature().getName();
        log.info("方法名：{}", methodName);

        //3.获取目标对象的方法参数
        Object[] args = joinPoint.getArgs();
        log.info("方法参数：{}", Arrays.toString(args));


    }
}
