package com.cmt.likesystemproject;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.cmt.likesystemproject.mapper")
public class LikeSystemProjectApplication {

    public static void main(String[] args)
    {
        SpringApplication.run(LikeSystemProjectApplication.class, args);
    }

}
