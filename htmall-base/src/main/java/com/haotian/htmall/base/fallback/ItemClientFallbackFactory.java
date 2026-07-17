package com.haotian.htmall.base.fallback;

import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.haotian.htmall.base.client.ItemClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: Feign降级工厂，区分限流和业务异常
 * @Date: 2025-07-30-09:29
 */
@Slf4j
public class ItemClientFallbackFactory implements FallbackFactory<ItemClient> {
    @Override
    public ItemClient create(Throwable cause) {
        if (cause instanceof BlockException) {
            log.warn("Sentinel限流触发: {}", cause.getMessage());
            return new ItemClient() {
                @Override
                public String remove() {
                    return "请求限流，请稍后重试";
                }
            };
        }
        log.error("Feign调用异常，服务降级: {}", cause.getMessage());
        return new ItemClient() {
            @Override
            public String remove() {
                return "服务降级";
            }
        };
    }
}
