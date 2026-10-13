package com.study.mapper;

import com.study.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper {
    /*
    * 获取部门列表
    * */
    @Select("select * from dept order by update_time desc")
    List<Dept> findAll();

    /*
    * 删除部门
    * */
    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);


    /*
    * 添加部门
    * */
    @Insert("insert into dept(name,create_time,update_time) values(#{name},#{createTime},#{updateTime})")
    void insert(Dept dept);


    /*
    * 根据id查询部门
    * */
    @Select("select * from dept where id=#{id}")
    Dept findById(Integer id);


    /*
    * 修改部门信息
    * */
    @Update("update dept set name=#{name},update_time=#{updateTime} where id=#{id}")
    void update(Dept dept);

    /*
    * 统计部门下是否有员工
    * */
    @Select("select count(*) from emp where dept_id=#{id}")
    int countEmpByDeptId(Integer id);
}
