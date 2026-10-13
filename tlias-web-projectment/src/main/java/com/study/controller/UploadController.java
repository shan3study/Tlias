package com.study.controller;

import com.study.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.study.utils.AliyunOSSOperator;



@RestController
@Slf4j
public class UploadController {


    /*
    * //本地存储方案
    @PostMapping("/upload")
    private Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("name: {}, age: {}, file: {}", name, age, file);
        //获取原始的文件名
        String originalFilename = file.getOriginalFilename();

        //设置UUID文件名
        String uuid = UUID.randomUUID().toString();
        //获取文件扩展名后拼接
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newfliename = uuid+extension;

        //保存文件
        file.transferTo(new File("F:/develop/images/"+newfliename));
        return Result.success();
    }*/
    @Autowired
    private AliyunOSSOperator ossOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
            log.info("文件上传: {}", file.getOriginalFilename());
            //上传文件到OSS
            String url = ossOperator.upload(file.getBytes(), file.getOriginalFilename());
            return Result.success(url);
    }
}