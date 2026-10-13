package com.study.exception;

import com.study.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    //全局异常处理
    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("全局异常处理",e);
        return Result.error("程序出错了，请联系管理员");
    }

    //唯一约束异常处理
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        log.error("唯一约束异常处理",e);
        //获取错误信息
        String msg =e.getMessage();//Cause: java.sql.SQLIntegrityConstraintViolationException: Duplicate entry '13423451245' for key 'emp.phone'
        //找到错误字段的索引位置
        int index = msg.indexOf("Duplicate entry");
        //获取错误字段
        String erroMsg = msg.substring(index);// Duplicate entry '13423451245' for key 'emp.phone'
        //获取唯一约束的字段,将错误字段按空格分割
        String[] split = erroMsg.split(" ");
        //获取唯一约束的字段
        String key = split[2];//13423451245

        return Result.error(key+"已存在，请更改");
    }

    //业务异常处理
    @ExceptionHandler
    public Result handleBusinessException(BusinessException e){
        log.error("业务异常处理",e);
        return Result.error(e.getMessage());
    }

}