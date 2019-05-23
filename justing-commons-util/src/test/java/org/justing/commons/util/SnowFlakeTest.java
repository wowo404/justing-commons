package org.justing.commons.util;

import org.junit.Test;

import java.util.UUID;

public class SnowFlakeTest {

    @Test
    public void getNextId() {
        SnowFlake snowFlake = new SnowFlake(1L, 1L);
        System.out.println(snowFlake.getNextId());
        String uuid = UUID.randomUUID().toString().replace("-", "");
        System.out.println(uuid);
    }
}
