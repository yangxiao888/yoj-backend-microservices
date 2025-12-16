package com.yx.yojbackendjudgeservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication()
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
@ComponentScan("com.yx")
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.yx.yojbackendserviceclient.service"})
public class YojBackendJudgeServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(YojBackendJudgeServiceApplication.class, args);
    }

}
