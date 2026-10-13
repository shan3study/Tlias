package com.study.controller;

import com.study.pojo.*;
import com.study.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/emps")
@Slf4j
public class EmpController {

    @Autowired
    private EmpService empService;

    /*
    * 条件分页查询
    * */
    @GetMapping
    public Result list(EmpQueryParm empQueryParm){
        log.info("分页查询参数:{}",empQueryParm);
        PageResult pageResult = empService.list(empQueryParm);
        return Result.success(pageResult);
    }

    /*
    * 删除员工
    * */
    @DeleteMapping
    public Result deleteByids(@RequestParam List<Integer> ids){
        log.info("删除员工ID:{}",ids);
        empService.deleteByids(ids);
        return Result.success();
    }

    /*
    * 添加员工
    * */
    @PostMapping
    public Result add(@RequestBody Emp emp){
        log.info("添加员工:{}",emp);
        empService.add(emp);
        return Result.success();
    }

    /*
    * 根据id查询员工详情
    * */
    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id){
        log.info("根据员工ID查询员工详情:{}",id);
        Emp emp = empService.selectById(id);
        return Result.success(emp);
    }

    /*
    * 修改员工
    * */
    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("修改员工:{}",emp);
        empService.update(emp);
        return Result.success();
    }

    /*
    * 查询所有员工
    * */
    @GetMapping("/list")
    public Result listAll(){
        log.info("查询所有员工");
        List<Emp> list = empService.listAll();
        return Result.success(list);
    }
}
