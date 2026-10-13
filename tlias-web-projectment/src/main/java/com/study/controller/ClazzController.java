package com.study.controller;

import com.study.pojo.Clazz;
import com.study.pojo.ClazzQueryParm;
import com.study.pojo.PageResult;
import com.study.pojo.Result;
import com.study.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {

    @Autowired
    private ClazzService clazzService;

    /*
    * 分页查询班级列表
    * */
    @GetMapping
    public Result getClazzs(ClazzQueryParm clazzQueryParm) {
        log.info("班级分页查询参数:{}", clazzQueryParm);
        PageResult pageResult = clazzService.getClazzs(clazzQueryParm);
        return Result.success(pageResult);
    }

    /*
    * 添加班级
    * */
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz) {
        log.info("添加班级参数:{}", clazz);
        clazzService.addClazz(clazz);
        return Result.success();
    }

    /*
    * 根据ID查询班级
    * */
    @GetMapping("/{id}")
    public Result getClazzById(@PathVariable Integer id) {
        log.info("根据ID查询班级参数:{}", id);
        Clazz clazz = clazzService.getClazzById(id);
        return Result.success(clazz);
    }

    /*
    * 修改班级信息
    * */
    @PutMapping
    public Result updateClazz(@RequestBody Clazz clazz) {
        log.info("修改班级参数:{}", clazz);
        clazzService.updateClazz(clazz);
        return Result.success();
    }

    /*
    * 删除班级
    * */
    @DeleteMapping("/{id}")
    public Result deleteClazz(@PathVariable Integer id) {
        log.info("删除班级参数:{}", id);
        clazzService.deleteClazz(id);
        return Result.success();
    }

    /*
    *查询所有班级
    * */
    @GetMapping("/list")
    public Result listClazzs() {
        log.info("查询所有班级");
        List<Clazz> clazzs = clazzService.listClazzs();
        return Result.success(clazzs);
    }

}
