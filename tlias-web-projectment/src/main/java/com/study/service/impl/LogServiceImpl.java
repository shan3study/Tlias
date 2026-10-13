package com.study.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.study.mapper.OperateLogMapper;
import com.study.pojo.LogQueryParm;
import com.study.pojo.OperateLog;
import com.study.pojo.PageResult;
import com.study.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {

    @Autowired
    private OperateLogMapper operateLogMapper;
    @Override
    public PageResult logPage(LogQueryParm logQueryParm) {
        PageHelper.startPage(logQueryParm.getPage(), logQueryParm.getPageSize());
        List<OperateLog> list = operateLogMapper.logPage(logQueryParm);
        Page<OperateLog> page = (Page<OperateLog>) list;
        return new PageResult(page.getTotal(), page.getResult());
    }
}
