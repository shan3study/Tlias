package com.study.service.impl;

import com.study.mapper.EmpMapper;
import com.study.mapper.StudentMapper;
import com.study.pojo.JobOption;
import com.study.pojo.StudentList;
import com.study.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private StudentMapper studentMapper;

    /*
    * 统计员工职位人数
    * */
    @Override
    public JobOption countEmpJob() {
        //1.调用mapper接口,获取统计结果封装在List<Map<String, Object>>集合中
        List<Map<String, Object>> list = empMapper.getEmpJobData();//pos:职位,num:人数
        //将List<Map<String, Object>>集合里的map集合的key值和value值分别封装在List<String>和List<Integer>集合中
        List<Object> pos = list.stream().map(jobkey -> jobkey.get("pos")).toList();
        List<Object> count = list.stream().map(jobkey -> jobkey.get("num")).toList();

        return new JobOption(pos,count);
    }

    /*
    * 统计员工性别人数
    * */
    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        List<Map<String, Object>> list = empMapper.getEmpGenderData();
        return list;
    }

    /*
    * 统计班级人数
    * */
    @Override
    public StudentList getStudentCountData() {
        List<Map<String, Object>> list = studentMapper.getStudentCountData();
        List<String> clazzList = list.stream().map(clazz -> (String) clazz.get("clazzList")).toList();
        List<Number> dataList = list.stream().map(clazz -> (Number) clazz.get("dataList")).toList();
        return new StudentList(clazzList, dataList);
    }


    /*
    * 统计班级学员学历人数
    * */
    @Override
    public List<Map<String, Object>> getStudentDegreeData() {
        List<Map<String, Object>> list = studentMapper.getStudentDegreeData();
        return list;
    }


}