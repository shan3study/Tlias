package com.study.Filter;


import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import com.study.utils.JwtUtils;

import java.io.IOException;
import java.util.Set;

//Filter 干脏活累活（编码、安全头部），Interceptor 干业务活（鉴权、日志）。
@Slf4j
@WebFilter("/*") //拦截所有路径
public class TokenFilter implements Filter {

    //设置set集合，将登录地址添加到集合中
    private static final Set<String> loginUrls = Set.of("/login");

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        //1.获取请求路径
        //将servletRequest强转成HttpservletRequest  并获取请求路径
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        String url = request.getRequestURI();// 请求路径  localhost:8080后的路径
        
        //2.判断路径是否为登录接口 用集合的contains方法做精准匹配
        if(loginUrls.contains(url)){
            //如果是登录接口，直接放行
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        //3.不是登录接口，获取请求头中的token字符串
        String token = request.getHeader("token");

        //4.判断token是否存在，如果不存在，返回401错误
        //isBlank()方法判断字符串是否为空或只包含空格字符  isEmpty()方法判断字符串是否为空
        if(token == null||token.isBlank()){
            log.info("抱歉，您的令牌不存在或者为空");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        //5.token存在，判断token是否有效
        try{
            JwtUtils.parseJwt(token);
        }catch (Exception e){
            log.info("抱歉，您的令牌无效");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        //6.token有效，放行
        filterChain.doFilter(servletRequest, servletResponse);
    }
}