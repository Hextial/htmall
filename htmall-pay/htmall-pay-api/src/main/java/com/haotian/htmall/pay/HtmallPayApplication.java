package com.haotian.htmall.pay;

import com.haotian.htmall.base.config.DefaultFeignConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = "com.haotian.htmall")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.haotian.htmall.base.client",defaultConfiguration = DefaultFeignConfig.class)
public class HtmallPayApplication {

    public static void main(String[] args) {
        SpringApplication.run(HtmallPayApplication.class, args);
    }

}
