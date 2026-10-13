package com.study.controller;

import com.study.pojo.JobOption;
import com.study.pojo.Result;
import com.study.pojo.StudentList;
import com.study.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/report")
public class ReportController {

    @Autowired
    private ReportService reportService;


    /*
    * 统计员工职位人数
    * */
    @GetMapping("/empJobData")
    public Result empJobData(){
        log.info("统计员工职位人数");
        JobOption jobOption = reportService.countEmpJob();
        return Result.success(jobOption);
    }

    /*
    * 统计员工性别人数
    * */
    @GetMapping("/empGenderData")
    public Result empGenderData(){
        log.info("统计员工性别人数");
        List<Map<String, Object>> list = reportService.getEmpGenderData();
        return Result.success(list);
    }

    /*
    * 统计班级人数
    * */
    @GetMapping("/studentCountData")
    public Result studentCountData(){
        log.info("统计班级人数");
        StudentList studentList = reportService.getStudentCountData();
        return Result.success(studentList);
    }

    /*
    * 统计班级学员学历人数
    * */
    @GetMapping("/studentDegreeData")
    public Result studentDegreeData(){
        log.info("统计班级学员学历人数");
        List<Map<String, Object>> list = reportService.getStudentDegreeData();
        return Result.success(list);
    }
}