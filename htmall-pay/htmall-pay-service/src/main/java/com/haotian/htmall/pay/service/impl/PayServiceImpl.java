package com.haotian.htmall.pay.service.impl;

import com.haotian.htmall.base.client.ItemClient;
import com.haotian.htmall.base.client.UserClient;
import com.haotian.htmall.pay.service.PayService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: 支付服务实现
 * @Date: 2025-07-29-17:17
 */
@Service
@RequiredArgsConstructor
public class PayServiceImpl implements PayService {
    private final ItemClient itemClient;
    private final UserClient userClient;

    @Override
    public String pay() {
        //修改订单状态
        //调用user服务扣减用户余额
        userClient.remove();
        //调用item服务扣减商品库存
        return itemClient.remove();
    }
}
