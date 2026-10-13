package com.study.controller;

import com.study.pojo.PageResult;
import com.study.pojo.Result;
import com.study.pojo.Student;
import com.study.pojo.StudentQueryParm;
import com.study.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Slf4j
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 分页查询所有学生
     */
    @GetMapping
    public Result page(StudentQueryParm studentQueryParm){
        PageResult pageResult = studentService.page(studentQueryParm);
        return Result.success(pageResult);
    }

    /*
    * 添加学员
    * */
    @PostMapping
    public Result addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return Result.success();
    }

    /*
    * 根据ID查询学员详情
    * */
    @GetMapping("/{id}")
    public Result getStudentById(@PathVariable Integer id){
        Student student = studentService.getStudentById(id);
        return Result.success(student);
    }

    /*
    * 修改学员信息
    * */
    @PutMapping
    public Result updateStudent(@RequestBody Student student){
        studentService.updateStudent(student);
        return Result.success();
    }

    /*
    * 删除学员信息
    * */
    @DeleteMapping("/{ids}")
    public Result deleteStudent(@PathVariable List<Integer> ids){
        studentService.deleteStudent(ids);
        return Result.success();
    }

    /*
    * 违纪处理
    * */
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score){
        studentService.violation(id, score);
        return Result.success();
    }
}
