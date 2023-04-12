package com.rising.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MyWebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //拦截
        registry.addInterceptor(new MyHandlerInterceptor())
                // 对所有请求进行拦截
                .addPathPatterns("/**")
                // 排除 登录、注册、重置密码等 请求
                .excludePathPatterns(
                        "/backend/user/**",
                        "/swagger-resources/**",
                        "/v3/api-docs",
                        "/swagger-ui/**",
                        "/backend/route/**"
                );
    }
}