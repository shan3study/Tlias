package com.study.service.impl;

import com.study.anno.Config;
import com.study.exception.BusinessException;
import com.study.mapper.DeptMapper;
import com.study.pojo.Dept;
import com.study.service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DeptServiceImpl implements DeptService {

    @Autowired
    private DeptMapper deptMapper;

    /*
    * 查询部门列表
    * */
    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    /*
    * 删除部门
    * */
    @Config
    @Override
    public void deleteById(Integer id) {
        //统计部门下是否有员工
        int count = deptMapper.countEmpByDeptId(id);
        if(count>0){
            throw new BusinessException("对不起，当前部门下有员工，不能直接删除！");
        }
        deptMapper.deleteById(id);
    }

    /*
    * 添加部门
    * */
    @Config
    @Override
    public void addDept(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.insert(dept);
    }

    /*
    * 根据id查询部门
    * */
    @Override
    public Dept findById(Integer id) {
        return deptMapper.findById(id);
    }

    /*
    * 修改部门信息
    * */
    @Config
    @Override
    public void updateDept(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.update(dept);
    }
}