package com.haotian.htmall.base.client;

import org.springframework.cloud.openfeign.FeignClient;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description:
 * @Date: 2025-07-30-09:26
 */
@FeignClient(value = "pay-api")
public interface PayClient {
}
