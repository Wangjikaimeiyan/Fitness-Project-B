package com.fitness.fiflter;

import com.fitness.Utils.CurrentHolder;
import com.fitness.Utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.time.LocalDateTime;

//拦截器类
@Slf4j
@WebFilter(value = "/*", asyncSupported = true)
public class FitnessFiflter implements Filter {
    @Override
    public void doFilter(ServletRequest/* 请求*/ servletRequest, ServletResponse/* 响应*/ servletResponse, FilterChain/* 过滤器链*/ filterChain)
            throws IOException, ServletException {
//        1, 获取请求
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
//        2, 获取请求的URI
        String requestURI = request.getRequestURI();
        log.info("时间:{},收到请求{}", LocalDateTime.now(), requestURI);
//        3, 放行白名单
        if (requestURI.equals("/manager/login") || requestURI.equals("/android/login")) {
//            放行
            log.info("时间:{},放行{}", LocalDateTime.now(), requestURI);
            filterChain.doFilter(request, response);
            return;
        }
//        4, 判断是否登录，获取token
        String token = request.getHeader("token");
//        5, 如果token是空，返回401
        if (token == null || token.isEmpty()){
            log.info("时间:{},token为空，返回401{}", LocalDateTime.now(), requestURI);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
//        6, if token 不为空，则进行JWT校验
        try {
            Claims claims = JwtUtils.parseJWT(token);
            Integer managerId = claims.get("id", Integer.class);
            Integer uid = claims.get("id", Integer.class); // 安卓端用户标识

            if (managerId != null) {
                CurrentHolder.setCurrentId(managerId);
            } else if (uid != null) {
                CurrentHolder.setCurrentId(uid);
            } else {
                log.info("时间:{},未登录，返回401{}", LocalDateTime.now(), requestURI);
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
        } catch (Exception e) {
            log.info("令牌验证失败");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
//          7, 放行
        log.info("令牌验证成功");
        filterChain.doFilter(request, response);
        CurrentHolder.remove(); // 删除当前线程内存

    }
}
