package com.example.intel.web;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.intel")
@MapperScan("com.example.intel.dao.mapper")
public class IntelKbApplication {
    public static void main(String[] args) {
        SpringApplication.run(IntelKbApplication.class,args);
    }
}
