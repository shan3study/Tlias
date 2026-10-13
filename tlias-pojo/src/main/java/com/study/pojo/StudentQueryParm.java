package com.study.pojo;

import lombok.Data;

@Data
public class StudentQueryParm {
    private Integer page;
    private Integer pageSize;
    private String name;
    private Integer degree;
    private Integer clazzId;
}
