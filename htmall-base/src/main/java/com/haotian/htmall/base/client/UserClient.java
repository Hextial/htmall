package com.haotian.htmall.base.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description:
 * @Date: 2025-07-30-09:27
 */
@FeignClient(value = "user-api")
public interface UserClient {
    @PutMapping("/user/remove")
    void remove();
}
