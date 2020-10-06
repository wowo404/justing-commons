package org.justing.commons.util.crypto;

import org.junit.Test;

import java.util.UUID;

import static org.junit.Assert.*;

public class MD5Test {

    @Test
    public void encrypt() {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        System.out.println(uuid);
        String encrypt = MD5.encrypt("123456" + uuid);
        System.out.println(encrypt);
    }
}