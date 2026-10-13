package com.study.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
//@Aspect
@Slf4j
@Order(2)//切面类执行顺序：按照类的字母和数字大小排序，如果加了Order注解，按照Order注解的值排序，数字越小越先执行
//通知类型
public class MyAscept {
    //execution — 基于方法路径匹配


    //公共切入点表达式
    //execution(修饰符(可省略) 返回值类型 类包名(可省略，但不建议省略,会加大搜索范围，降低效率).方法名(参数列表))
    //* 表示任意的（一个）方法,返回值类型，类名，包名，方法名，参数    .. 表示任意多个参数,包名,类名
    @Pointcut("execution(* com.study.service.impl.*.*(..))")
    private void pointcut() {
    }

    //1.前置通知  在方法执行前执行
    @Before("pointcut()")
    public void before() {
        log.info("Before");
    }

    //2.环绕通知  在方法执行前后执行
    @Around("pointcut()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        log.info("Around");
        return pjp.proceed();
    }

    //3.后置通知  在方法执行后执行，无论方法是否抛出异常都会执行
    @After("pointcut()")
    public void after() {
        log.info("After");
    }

    //4.异常后通知  在方法执行后只有在抛出异常时执行
    @AfterThrowing("pointcut()")
    public void afterThrowing() {
        log.info("AfterThrowing");
    }

    //5.返回后通知 在方法执行后不报出异常时执行
    @AfterReturning("pointcut()")
    public void afterReturning() {
        log.info("AfterReturning");
    }
}
