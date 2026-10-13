package com.study.controller;

import com.study.pojo.Dept;
import com.study.pojo.Result;
import com.study.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/depts")
@Slf4j
public class DeptController {

    @Autowired
    private DeptService deptService;

    /*
     * 获取部门列表
     * */
    @GetMapping
    public Result list() {
        log.info("获取部门列表");
        List<Dept> list = deptService.findAll();
        return Result.success(list);
    }

    /*
    * 删除部门
    * */
    @DeleteMapping()
    public Result delete(@RequestParam Integer id) {
        log.info("删除部门: {}", id);
        deptService.deleteById(id);
        return Result.success();
    }

    /*
    * 添加部门
    * */
    @PostMapping
    public Result addDept(@RequestBody Dept dept) {
        log.info("添加部门: {}", dept.getName());
        deptService.addDept(dept);
        return Result.success();
    }

    /*
    * 根据id查询部门
    * */
    @GetMapping("/{id}")
    public Result findById(@PathVariable Integer id){
        log.info("根据id查询部门: {}", id);
        Dept dept=deptService.findById(id);
        return Result.success(dept);
    }

    /*
    * 修改部门信息
    * */
    @PutMapping
    public Result updateDept(@RequestBody Dept dept){
        log.info("修改部门信息: {}", dept.getName());
        deptService.updateDept(dept);
        return Result.success();
    }
}
