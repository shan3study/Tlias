package com.study.service;

import com.study.pojo.Dept;

import java.util.List;

public interface DeptService {

    /*
    * 获取部门列表
    * */
    List<Dept> findAll();


    /*
    * 删除部门
    * */
    void deleteById(Integer id);


    /*
    * 添加部门
    * */
    void addDept(Dept dept);


    /*
    * 根据id查询部门
    * */
    Dept findById(Integer id);


    /*
    * 修改部门信息
    * */
    void updateDept(Dept dept);
}
