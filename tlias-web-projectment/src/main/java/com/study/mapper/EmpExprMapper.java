package com.study.mapper;

import com.study.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EmpExprMapper{

    /*
    * 批量添加工作经历
    * */
    void insertBatch(List<EmpExpr> exprList);

    /*
    * 根据员工ID查询工作经历
    * */
    List<EmpExpr> selectByEmpId(Integer id);


    /*
    * 根据员工ID列表批量删除工作经历
    * */
    void deleteByEmpIds(List<Integer> empIds);
}