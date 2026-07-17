package com.haotian.htmall.base.client;

import com.haotian.htmall.base.fallback.ItemClientFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description:
 * @Date: 2025-07-30-09:25
 */
@FeignClient(value = "item-api", fallbackFactory = ItemClientFallbackFactory.class)
public interface ItemClient {
    @PutMapping("/item/remove")
    String remove();
}
