package com.study.controller;

import com.study.pojo.LogQueryParm;
import com.study.pojo.PageResult;
import com.study.pojo.Result;
import com.study.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/log")
@Slf4j
@RestController
public class LogController {
    @Autowired
    private LogService logService;
    /*
    * 日志列表分页查询
    * */
    @GetMapping("/page")
    public Result logPage(LogQueryParm logQueryParm){
        log.info("日志列表分页查询参数:{}", logQueryParm);
        PageResult pageResult = logService.logPage(logQueryParm);
        return Result.success(pageResult);
    }
}
