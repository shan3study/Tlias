package com.study.service;

import com.study.pojo.PageResult;
import com.study.pojo.Student;
import com.study.pojo.StudentQueryParm;

import java.util.List;

public interface StudentService {

    /*
    * 分页查询所有学生
    * */
    PageResult page(StudentQueryParm studentQueryParm);


    /*
    * 添加学员
    * */
    void addStudent(Student student);

    /*
    * 根据ID查询学员详情
    * */
    Student getStudentById(Integer id);


    /*
    * 修改学员信息
    * */
    void updateStudent(Student student);

    /*
    * 删除学员信息
    * */
    void deleteStudent(List<Integer> ids);

    /*
    * 违纪处理
    * */
    void violation(Integer id, Integer score);
}
