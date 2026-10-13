package com.study.service.impl;

import com.study.mapper.EmpLogMapper;
import com.study.pojo.EmpLog;
import com.study.service.EmpLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpLogServiceImpl implements EmpLogService {
    @Autowired
    private EmpLogMapper empLogMapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void insert(EmpLog empLog) {
        empLogMapper.insert(empLog);
    }
}