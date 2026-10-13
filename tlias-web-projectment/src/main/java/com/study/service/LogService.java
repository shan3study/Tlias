package com.study.service;

import com.study.pojo.LogQueryParm;
import com.study.pojo.PageResult;

public interface LogService {
    /*
    * 日志列表分页查询
    * */
    PageResult logPage(LogQueryParm logQueryParm);
}
