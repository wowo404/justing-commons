package org.justing.commons.util;

import org.junit.Test;
import org.justing.commons.util.crypto.RSA;

public class RSATest {

    public static final String publicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAlJySdHBLm0EsXKdht5P8qwagD9BrzdcelZw0Y+O7czdl/BNXvd7cbDyS043mv7+0jBebmbisM+0QjPlmW33vcr8h0u0XnV96TTrMsYRKz7Xdt6Gd1VjeoIgY8yfMAk+mKwbodCOzfaQLPf8q2DM5UoaogRSLEiocpHHHBTO39ZliEo3kLmCA9BnNx7RrKto2CU2K0PtPcWtqeS/H9m8SMSa6ah1mhVGWV7UM4kSgrVDYXp5NszkfORmHDbPo5KH9USktl1SDoY7btCJxA6yDy3NJYiTScteGQDbeiyFgFz1lImNyrQUUpzyAB1cKzjP8SzHu2fRtGZa29PfQl9GZRwIDAQAB";
    @Test
    public void encrypt() {
        String content = "{\"name\":\"liu\",\"idCardType\":\"1\",\"idCardNo\":\"360782198709020035\"}";
        String encrypt = RSA.encrypt(content, publicKey);
        System.out.println(encrypt);
    }
}