package com.cmt.likesystemproject;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Random;

@SpringBootTest
class LikeSystemProjectApplicationTests {

    @Test
    void contextLoads() {
        Random random = new Random();
        int i = random.nextInt();
        System.out.println();
    }

}
