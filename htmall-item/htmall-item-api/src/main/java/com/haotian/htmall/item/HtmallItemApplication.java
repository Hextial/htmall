package com.haotian.htmall.item;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class HtmallItemApplication {

    public static void main(String[] args) {
        SpringApplication.run(HtmallItemApplication.class, args);
    }

}
