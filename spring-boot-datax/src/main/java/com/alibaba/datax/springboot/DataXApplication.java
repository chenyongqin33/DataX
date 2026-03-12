package com.alibaba.datax.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class DataXApplication {

    public static void main(String[] args) {
        SpringApplication.run(DataXApplication.class, args);
    }
}
