package com.zafu.config;

import com.zafu.interceptor.LoginInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private LoginInterceptor loginInterceptor;

    // 1. 解决跨域问题（关键点！）
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")               // 所有接口
                .allowedOriginPatterns("*")      // 支持所有来源
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 支持所有方法
                .allowCredentials(true)          // 允许携带cookie
                .maxAge(3600);                   // 缓存时间
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册登录拦截器
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/**")  // 默认拦截所有路径
                .excludePathPatterns("/user/login", "/user/register") // 排除登录和注册接口，否则谁也进不去
                // 👇👇👇 加上这一行！放行诗文相关的所有接口 👇👇👇
                .excludePathPatterns("/api/poems/**","/error");
    }
}