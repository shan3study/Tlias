package com.study.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

//@Aspect
@Slf4j
@Component
public class MyAscept2 {
    //@annotation — 基于注解匹配
    @Before("@annotation(com.study.anno.Config)")
    public void beforr(){
        log.info("before");
    }
}
