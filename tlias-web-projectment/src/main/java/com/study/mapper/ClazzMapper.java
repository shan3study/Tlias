package com.study.mapper;

import com.study.pojo.Clazz;
import com.study.pojo.ClazzQueryParm;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ClazzMapper {

    /*
    * 分页查询班级列表
    * */
    List<Clazz> getClazzs(ClazzQueryParm clazzQueryParm);


    /*
    * 添加班级
    * */
    void insert(Clazz clazz);

    /*
    * 根据ID查询班级
    * */
    Clazz getClazzById(Integer id);


    /*
    * 修改班级信息
    * */
    void update(Clazz clazz);

    /*
    * 删除班级
    * */
    void deleteClazz(Integer id);

    /*
    * 统计班级下的学生人数
    * */
    int countId(Integer id);

    /*
    * 查询所有班级
    * */
    List<Clazz> listClazzs();
}
