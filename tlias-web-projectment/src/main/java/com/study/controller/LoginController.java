package com.study.controller;

import com.study.pojo.Emp;
import com.study.pojo.Login;
import com.study.pojo.Result;
import com.study.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
@Slf4j
public class LoginController {
    @Autowired
    private EmpService empService;

    /*
    * 登录员工
    * */
    @PostMapping
    public Result login(@RequestBody Emp emp){
        log.info("登录员工:{}",emp);
        Login login = empService.login(emp);
        return Result.success(login);
    }
}
