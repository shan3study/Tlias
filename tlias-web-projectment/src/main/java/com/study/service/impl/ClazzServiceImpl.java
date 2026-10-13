package com.study.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.study.exception.BusinessException;
import com.study.mapper.ClazzMapper;
import com.study.pojo.Clazz;
import com.study.pojo.ClazzQueryParm;
import com.study.pojo.PageResult;
import com.study.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    @Autowired
    private ClazzMapper clazzMapper;



    /*
    * 分页查询班级列表
    * */
    @Override
    public PageResult getClazzs(ClazzQueryParm clazzQueryParm) {
        PageHelper.startPage(clazzQueryParm.getPage(),clazzQueryParm.getPageSize());
        List<Clazz> list = clazzMapper.getClazzs(clazzQueryParm);
        Page<Clazz> page = (Page<Clazz>) list;
        return new PageResult(page.getTotal(),page.getResult());
    }

    /*
    * 添加班级
    * */
    @Override
    public void addClazz(Clazz clazz) {
        if (clazz.getEndDate() != null && clazz.getBeginDate() != null
                && !clazz.getEndDate().isAfter(clazz.getBeginDate())) {
            throw new BusinessException("结课时间必须晚于开课时间");
        }
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }


    /*
    * 根据ID查询班级
    * */
    @Override
    public Clazz getClazzById(Integer id) {
        return clazzMapper.getClazzById(id);
    }

    /*
    * 修改班级信息
    * */
    @Override
    public void updateClazz(Clazz clazz) {
        if (clazz.getEndDate() != null && clazz.getBeginDate() != null
                && !clazz.getEndDate().isAfter(clazz.getBeginDate())) {
            throw new BusinessException("结课时间必须晚于开课时间");
        }
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    /*
    * 删除班级
    * */
    @Override
    public void deleteClazz(Integer id) {
        //统计班级下的学生人数
        int count =clazzMapper.countId(id);
        if(count>0){
            throw new BusinessException("班级下有学生，不能删除");
        }
        clazzMapper.deleteClazz(id);
    }

    /*
    * 查询所有班级
    * */
    @Override
    public List<Clazz> listClazzs() {
        return clazzMapper.listClazzs();
    }
}