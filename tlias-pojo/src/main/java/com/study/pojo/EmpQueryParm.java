package com.study.pojo;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class EmpQueryParm {
    private Integer page; //当前页码
    private Integer pageSize; //每页条数
    private String name; //姓名
    private Integer gender; //性别 1男 2女
    @DateTimeFormat(pattern = "yyyy-MM-dd")//日期格式  请求体为请求参数格式  ?begin=2023-01-01&end=2023-01-31
    private LocalDate begin; //开始时间
    @DateTimeFormat(pattern = "yyyy-MM-dd")//日期格式
    private LocalDate end; //结束时间
//    @JsonFormat(pattern = "yyyy-MM-dd")//日期格式  请求体为json格式  {"begin":"2023-01-01","end":"2023-01-31"}
}
