package com.haotian.htmall.base.config;

import com.haotian.htmall.base.fallback.ItemClientFallbackFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description:
 * @Date: 2025-07-30-10:04
 */
@Configuration
public class DefaultFeignConfig {
    @Bean
    public ItemClientFallbackFactory itemClientFallbackFactory(){
        return new ItemClientFallbackFactory();
    }
}
