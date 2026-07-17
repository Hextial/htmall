package com.haotian.htmall.item.api;

import com.haotian.htmall.item.service.ItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: 商品相关接口
 * @Date: 2025-07-29-13:49
 */
@RestController
@Slf4j
@RequestMapping
@RequiredArgsConstructor
public class ItemController {
    private final ItemService itemService;

    @GetMapping("/hello")
    public String hello(){
        log.info("HelloWord");
        return "HelloWord";
    }

    //扣减库存
    @PutMapping("/remove")
    public String remove(){
        //int i = 1/0;
        log.info("扣减库存");
        return itemService.remove();
    }
}
