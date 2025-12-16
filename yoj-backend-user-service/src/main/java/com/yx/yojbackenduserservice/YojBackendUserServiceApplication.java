package com.yx.yojbackenduserservice;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication()
@MapperScan("com.yx.yojbackenduserservice.mapper")
@EnableAspectJAutoProxy(proxyTargetClass = true, exposeProxy = true)
@ComponentScan("com.yx")
public class YojBackendUserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(YojBackendUserServiceApplication.class, args);
    }

}
