package com.linshuo.second_hand.config;

import com.linshuo.second_hand.interceptor.JwtAuthenticationInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置类
 * 配置拦截器、跨域等
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private JwtAuthenticationInterceptor jwtAuthenticationInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 添加 JWT 认证拦截器
        registry.addInterceptor(jwtAuthenticationInterceptor)
                // 需要认证的接口路径
                .addPathPatterns("/api/products/**")      // 商品相关接口需要认证
                .addPathPatterns("/api/carpool/**")      // 拼车相关接口需要认证
                .addPathPatterns("/api/user/**")         // 用户相关接口需要认证
                .addPathPatterns("/api/comment/**")      // 评论相关接口需要认证
                .addPathPatterns("/api/favorite/**")     // 收藏相关接口需要认证
                .addPathPatterns("/api/notification/**") // 通知相关接口需要认证
                // 排除不需要认证的接口
                .excludePathPatterns("/api/auth/**")                    // 认证接口（登录、注册、退出）不需要认证
                .excludePathPatterns("/api/products/list")              // 商品列表查询不需要认证
                .excludePathPatterns("/api/products/detail/**")         // 商品详情不需要认证
                .excludePathPatterns("/api/products/search")            // 商品搜索不需要认证
                .excludePathPatterns("/api/comment/product/**")         // 商品评论列表不需要认证
                .excludePathPatterns("/uploads/**")                     // 静态资源不需要认证
                .excludePathPatterns("/api/carpool/list")               // 拼车列表查询不需要认证
                .excludePathPatterns("/api/carpool/detail/**")           // 拼车详情不需要认证
                .excludePathPatterns("/api/carpool/search");            // 拼车搜索不需要认证
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                // 允许的前端地址（Apifox/本地调试均放行，生产请收紧）
                .allowedOriginPatterns("*")
                // 允许的请求方法
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // 允许的请求头
                .allowedHeaders("*")
                // 允许携带认证信息（如 cookies、Authorization 头）
                .allowCredentials(true)
                // 预检请求的有效期（秒）
                .maxAge(3600);
    }

    /**
     * 配置静态资源映射
     * 用于访问上传的图片文件
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置上传文件的访问路径
        // 访问路径：/uploads/images/** 映射到本地文件夹：uploads/images/
        String projectRoot = System.getProperty("user.dir");
        String uploadPath = "file:" + projectRoot + "/uploads/images/";
        registry.addResourceHandler("/uploads/images/**")
                .addResourceLocations(uploadPath);
    }
}
