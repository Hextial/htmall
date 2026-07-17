package com.haotian.htmall.user.api;

import com.haotian.htmall.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author: 刘昊天
 * @Version 1.0
 * @Description: 用户相关接口
 * @Date: 2025-07-30-08:50
 */
@RestController
@Slf4j
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PutMapping("/remove")
    public String removeMoney(){
        log.info("扣减余额");
        userService.removeMoney();
        return "扣减余额成功";
    }

}
