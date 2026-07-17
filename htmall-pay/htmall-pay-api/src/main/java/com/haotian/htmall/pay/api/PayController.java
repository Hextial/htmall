package com.haotian.htmall.pay.api;

import com.haotian.htmall.pay.service.PayService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: 支付相关接口
 * @Date: 2025-07-29-17:14
 */
@RestController
@Slf4j
@RequestMapping
@RequiredArgsConstructor
public class PayController {
    @Resource
     private PayService payService;

    @PutMapping("/pay")
    public String pay(){
        log.info("用户支付");
        return payService.pay();
    }

}
