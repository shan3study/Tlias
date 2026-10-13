package com.study.service;

import com.study.pojo.Emp;
import com.study.pojo.EmpQueryParm;
import com.study.pojo.Login;
import com.study.pojo.PageResult;

import java.util.List;

public interface EmpService {

    /*
    * 条件分页查询
    * */
    PageResult list(EmpQueryParm empQueryParm);

    /*
    * 删除员工
    * */
    void deleteByids(List<Integer> ids);


    /*
    * 添加员工
    * */
    void add(Emp emp);


    /*
    * 根据id查询员工详情
    * */
    Emp selectById(Integer id);


    /*
    * 修改员工
    * */
    void update(Emp emp);

    /*
    * 查询所有员工
    * */
    List<Emp> listAll();

    /*
    * 登录员工
    * */
    Login login(Emp emp);
}
