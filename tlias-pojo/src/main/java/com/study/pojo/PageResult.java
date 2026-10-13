package com.study.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class PageResult {
    private Long total;//总记录数
    private Object rows;//当前页记录数
}
