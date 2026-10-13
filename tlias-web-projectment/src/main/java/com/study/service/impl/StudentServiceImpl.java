package com.study.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.study.mapper.StudentMapper;
import com.study.pojo.PageResult;
import com.study.pojo.Student;
import com.study.pojo.StudentQueryParm;
import com.study.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public PageResult page(StudentQueryParm studentQueryParm) {
        PageHelper.startPage(studentQueryParm.getPage(),studentQueryParm.getPageSize());
        List<Student> list = studentMapper.page(studentQueryParm);
        Page<Student> page = (Page<Student>) list;
        return new PageResult(page.getTotal(),page.getResult());
    }

    @Override
    public void addStudent(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.insert(student);
    }

    /*
    * 根据ID查询学员详情
    * */
    @Override
    public Student getStudentById(Integer id) {
        return studentMapper.selectById(id);
    }

    /*
    * 修改学员信息
    * */
    @Override
    public void updateStudent(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateById(student);
    }

    /*
    * 删除学员信息
    * */
    @Override
    public void deleteStudent(List<Integer> ids) {
        studentMapper.deleteBatchIds(ids);
    }

    /*
    * 违纪处理
    * */
    @Override
    public void violation(Integer id, Integer score) {
        studentMapper.violation(id,score);
    }
}
