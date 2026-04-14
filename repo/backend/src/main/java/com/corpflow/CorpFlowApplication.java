package com.corpflow;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.corpflow.mapper")
public class CorpFlowApplication {
    public static void main(String[] args) {
        SpringApplication.run(CorpFlowApplication.class, args);
    }
}
