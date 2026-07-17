package com.haotian.htmall.item.service.impl;

import com.haotian.htmall.item.service.ItemService;
import org.springframework.stereotype.Service;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description:
 * @Date: 2025-07-29-13:52
 */
@Service
public class ItemServiceImpl implements ItemService {
    @Override
    public String remove() {
        //扣减库存逻辑
        return "扣减库存成功";
    }
}
