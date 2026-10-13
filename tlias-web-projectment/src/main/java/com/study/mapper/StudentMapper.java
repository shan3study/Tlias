package com.study.mapper;

import com.study.pojo.Student;
import com.study.pojo.StudentQueryParm;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    /**
     * 分页查询所有学生
     */
       List<Student> page(StudentQueryParm studentQueryParm);

       /*
       * 添加学员
       * */
    void insert(Student student);


    /*
    * 根据ID查询学员详情
    * */
    Student selectById(Integer id);

    /*
    * 修改学员信息
    * */
    void updateById(Student student);

    /*
    * 删除学员信息
    * */
    void deleteBatchIds(List<Integer> ids);

    /*
    * 违纪处理
    * */
    void violation(Integer id, Integer score);

    /*
    * 统计班级人数
    * */
    List<Map<String, Object>> getStudentCountData();

    /*
    * 统计班级学员学历人数
    * */
    List<Map<String, Object>> getStudentDegreeData();
}
