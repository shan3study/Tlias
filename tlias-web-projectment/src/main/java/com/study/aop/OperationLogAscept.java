package com.study.aop;

import com.study.mapper.OperateLogMapper;
import com.study.pojo.OperateLog;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.study.utils.CurrentHolder;

import java.time.LocalDateTime;
import java.util.Arrays;


@Component
@Aspect
@Slf4j
public class OperationLogAscept {

    @Autowired
    private OperateLogMapper operateLogMapper;
    //操作日志
    @Around("@annotation(com.study.anno.Config)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        //1.获取当前时间
        long startTime = System.currentTimeMillis();

        //2.执行原始方法
        Object result = joinPoint.proceed();

        //3.获取当前时间
        long endTime = System.currentTimeMillis();

        //4.计算耗时
        long costTime = endTime - startTime;

        //5.创建操作日志对象
        OperateLog operateLog = new OperateLog();
        operateLog.setOperateEmpId(getCurrentId()); //操作人ID  1表示当前登录用户
        operateLog.setOperateTime(LocalDateTime.now()); //操作时间  当前时间
        operateLog.setClassName(joinPoint.getTarget().getClass().getName()); //操作类名  去掉包名
        operateLog.setMethodName(joinPoint.getSignature().getName()); //操作方法名
        operateLog.setMethodParams(Arrays.toString(joinPoint.getArgs())); //操作方法参数
        operateLog.setReturnValue(result!=null?result.toString():"void"); //操作方法返回值
        operateLog.setCostTime(costTime); //操作耗时


        //6.调用mapper接口方法插入操作日志到数据库
        operateLogMapper.insert(operateLog);

        //7.返回原始方法的执行结果
        return result;
    }

    private Integer getCurrentId(){
        return CurrentHolder.getCurrentId();
    }
}