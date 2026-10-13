package com.study.service;

import com.study.pojo.JobOption;
import com.study.pojo.StudentList;

import java.util.List;
import java.util.Map;

public interface ReportService {

    /*
    * 统计员工职位人数
    * */
    JobOption countEmpJob();


    /*
    * 统计员工性别人数
    * */
    List<Map<String, Object>> getEmpGenderData();


    /*
    * 统计班级人数
    * */
    StudentList getStudentCountData();

    /*
    * 统计班级学员学历人数
    * */
    List<Map<String, Object>> getStudentDegreeData();
}