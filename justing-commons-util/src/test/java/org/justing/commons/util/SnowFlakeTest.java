package org.justing.commons.util;

import org.junit.After;
import org.junit.Test;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SnowFlakeTest {

    private ExecutorService pool = Executors.newFixedThreadPool(500);

    @After
    public void destroy() {
        pool.shutdown();
    }

    @Test
    public void getNextId() {
        Set<Long> set = new HashSet<>();
        SnowFlake snowFlake = new SnowFlake(255L, 255L);
        //TODO:1000个线程，为什么总有几个线程会丢失，也没有抛出报错信息
        for (int i = 0; i < 1000; i++) {
            try {
                pool.submit(() -> {
                    Long nextId = snowFlake.nextId();
                    set.add(nextId);
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println(set.size());//TODO:set的size总会小于1000，why？？
    }
}
