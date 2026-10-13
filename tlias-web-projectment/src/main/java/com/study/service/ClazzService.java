package com.study.service;

import com.study.pojo.Clazz;
import com.study.pojo.ClazzQueryParm;
import com.study.pojo.PageResult;

import java.util.List;

public interface ClazzService {

    /*
    * 分页查询班级列表
    * */
    PageResult getClazzs(ClazzQueryParm clazzQueryParm);

    /*
    * 添加班级
    * */
    void addClazz(Clazz clazz);


    /*
    * 根据ID查询班级
    * */
    Clazz getClazzById(Integer id);

    /*
    * 修改班级信息
    * */
    void updateClazz(Clazz clazz);

    /*
    * 删除班级
    * */
    void deleteClazz(Integer id);

    /*
    * 查询所有班级
    * */
    List<Clazz> listClazzs();
}
