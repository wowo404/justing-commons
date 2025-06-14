package org.justing.commons.util;

import org.junit.Test;
import org.justing.commons.util.crypto.RSA;

public class RSATest {

    //public static final String publicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAlJySdHBLm0EsXKdht5P8qwagD9BrzdcelZw0Y+O7czdl/BNXvd7cbDyS043mv7+0jBebmbisM+0QjPlmW33vcr8h0u0XnV96TTrMsYRKz7Xdt6Gd1VjeoIgY8yfMAk+mKwbodCOzfaQLPf8q2DM5UoaogRSLEiocpHHHBTO39ZliEo3kLmCA9BnNx7RrKto2CU2K0PtPcWtqeS/H9m8SMSa6ah1mhVGWV7UM4kSgrVDYXp5NszkfORmHDbPo5KH9USktl1SDoY7btCJxA6yDy3NJYiTScteGQDbeiyFgFz1lImNyrQUUpzyAB1cKzjP8SzHu2fRtGZa29PfQl9GZRwIDAQAB";
    @Test
    public void encrypt() {
        String content = "{\"name\":\"liu\",\"idCardType\":\"1\",\"idCardNo\":\"360782198709020035\"}";
        RSA.KeyPairInfo keyPair = RSA.getKeyPair(2048);//生成密钥对
        String publicKey = keyPair.getPublicKey();
        String privateKey = keyPair.getPrivateKey();
        String encrypt = RSA.encrypt(content, publicKey);//公钥加密
        System.out.println("公钥加密后：" + encrypt);
        String decrypt = RSA.decrypt(encrypt, privateKey);//私钥解密
        System.out.println("私钥解密后：" + decrypt);
        //--------------
        String sign = RSA.sign(content, privateKey);//私钥生成签名
        System.out.println("生成签名：" + sign);
        boolean verify = RSA.verify(content, publicKey, sign);//验证签名
        System.out.println("验证签名结果：" + verify);
    }
}