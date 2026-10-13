package com.study.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.study.exception.BusinessException;
import com.study.mapper.EmpExprMapper;
import com.study.mapper.EmpMapper;
import com.study.pojo.*;
import com.study.service.EmpLogService;
import com.study.service.EmpService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import com.study.utils.JwtUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;

    /*
    * 条件分页查询
    * */
    @Override
    public PageResult list(EmpQueryParm empQueryParm) {
        //1.调用pagehelper分页查询
        PageHelper.startPage(empQueryParm.getPage(),empQueryParm.getPageSize());

        //2.调用mapper查询
        List<Emp> list = empMapper.list(empQueryParm);

        //3.返回结果
        Page<Emp> page = (Page<Emp>) list;
        return new PageResult(page.getTotal(),page.getResult());
    }

    /*
    * 删除员工
    * */
    @Transactional(rollbackFor = Exception.class)
    @Override    public void deleteByids(List<Integer> ids) {
        //1.调用empMapper删除员工的基本信息
        empMapper.deleteByids(ids);
        //2.调用empExprMapper删除员工的工作经历
        empExprMapper.deleteByEmpIds(ids);
    }


    /*
    * 添加员工
    * */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(Emp emp) {
        try {
            //1.调用empMapper添加员工基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            //1.调用empExprMapper添加/保存工作经历
            List<EmpExpr> exprList = emp.getExprList();
            //判断这个工作经历是否为空，如果有工作经历，则保存
            if(!CollectionUtils.isEmpty(exprList)){
                //2.1 遍历exprList，将empId赋值给expr的empId属性
                for (EmpExpr expr : exprList) {
                    expr.setEmpId(emp.getId());
                }
                empExprMapper.insertBatch(exprList);
            }

        } finally {
        //3.调用empLogService添加员工日日志
        EmpLog empLog = new EmpLog(null,LocalDateTime.now(),"新增员工"+emp);
        empLogService.insert(empLog);
        }



    }

    /*
    * 根据id查询员工详情
    * */
    @Override
    public Emp selectById(Integer id) {
        //1.调用empMapper查询员工基本信息
        Emp emp = empMapper.selectById(id);
        //2.如果员工不存在，直接返回null
        if (emp == null) {
            return null;
        }
        //3.调用empExprMapper查询员工经历
        List<EmpExpr> exprList = empExprMapper.selectByEmpId(emp.getId());
        emp.setExprList(exprList);
        return emp;
    }

    /*
    * 修改员工
    * */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(Emp emp) {
        //1.调用empMapper修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);
        //2.调用empExprMapper修改员工工作经历，先删除旧的工作经历，后保存新的工作经历
        //2.1 删除旧的工作经历
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));//Arrays.asList()方法将数组转换为List列表
        //2.2 保存新的工作经历
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)){
            for (EmpExpr expr : exprList) {
                expr.setEmpId(emp.getId());
            }
            empExprMapper.insertBatch(exprList);
        }


    }

    /*
    * 查询所有员工
    * */
    @Override
    public List<Emp> listAll() {
        return empMapper.listAll();
    }

    /*
    * 登录员工
    * */
    @Override
    public Login login(Emp emp) {
        //1.调用empMapper查询员工基本信息
         Login login = empMapper.selectByUsernameAndPassword(emp);
         //如果查询结果为空，说明登录失败，返回null
         if(login == null){
             throw new BusinessException("用户名或密码错误");
         }
         //登录成功，生成token
        HashMap<String, Object> claims = new HashMap<>();
         claims.put("id",login.getId());
         claims.put("username",login.getUsername());
        String token = JwtUtils.setJwt(claims);
         login.setToken(token);
         //如果查询结果不为空，说明登录成功，返回登录信息
         return login;

    }
}