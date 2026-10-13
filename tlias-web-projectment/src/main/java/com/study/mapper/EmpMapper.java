package com.study.mapper;

import com.study.pojo.Emp;
import com.study.pojo.EmpQueryParm;
import com.study.pojo.Login;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper {
    /*
    * 分页查询员工
    * */
    List<Emp> list(EmpQueryParm empQueryParm);

    /*
    * 删除员工
    * */
    void deleteByids(List<Integer> ids);

    /*
    * 添加员工
    * */
    void insert(Emp emp);

    /*
    * 根据id查询员工基本信息
    * */
    Emp selectById(Integer id);

    /*
    * 修改员工基本信息
    * */
    void update(Emp emp);

    /*
    * 统计各个职位的员工人数
    * */
    List<Map<String, Object>> getEmpJobData();

    /*
    * 统计员工性别人数
    * */
    List<Map<String, Object>> getEmpGenderData();

    /*
    * 查询所有员工
       * */
    List<Emp> listAll();


    /*
    * 登录员工
    * */
    Login selectByUsernameAndPassword(Emp emp);
}