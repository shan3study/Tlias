package com.study.interceptor;


import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import com.study.utils.CurrentHolder;
import com.study.utils.JwtUtils;

import java.util.HashSet;
import java.util.Set;
//Filter 干脏活累活（编码、安全头部），Interceptor 干业务活（鉴权、日志）。
@Slf4j
//@Component
public class TokenInterceptor implements HandlerInterceptor {
//    private static final Set<String> IGNORE_URLS = Set.of("/login");

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
//        //1.判断请求路径是否是登录路径
//        String uri = request.getRequestURI();
//        if (IGNORE_URLS.contains(uri)) {
//            return true;
//        }
        //2.判断请求头中是否有token
        String token = request.getHeader("token");
        if (token == null || token.isBlank()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        //3.判断token是否有效
        try {
            Claims claims = JwtUtils.parseJwt(token);
            CurrentHolder.setCurrentId(Integer.valueOf(claims.get("id").toString()));
            log.info("当前用户id：{}已被配置到CurrentHolder中", CurrentHolder.getCurrentId());
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        //5.放行
        log.info("token校验通过");
        return true;
    }

    /**
     * 后处理方法，有异常就不会执行
     */
//    @Override
//    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,  ModelAndView modelAndView) throws Exception {
//
//    }

    //最后一定执行，无论是否有异常，都要清除CurrentHolder
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        CurrentHolder.remove();
    }
}