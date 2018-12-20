package org.justing.commons.util;

import org.justing.commons.exception.GenericException;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 * aes
 */
public class AESUtil {
    /**
     * 密钥算法
     */
    private static final String KEY_ALGORITHM = "AES";
    private static final int KEY_SIZE = 128;
    /**
     * 加密/解密算法/工作模式/填充方法
     */
    public static final String CIPHER_ALGORITHM = "AES/ECB/PKCS5Padding";

    /**
     * 获取密钥
     */
    public static byte[] getKey() {
        try {
            KeyGenerator kg = KeyGenerator.getInstance(KEY_ALGORITHM);
            kg.init(KEY_SIZE);
            SecretKey secretKey = kg.generateKey();
            return secretKey.getEncoded();
        } catch (Exception e) {
            e.printStackTrace();
            throw new GenericException(e);
        }
    }

    /**
     * 加密
     */
    public static byte[] encrypt(byte[] text, byte[] key) {
        try {
            SecretKeySpec aesKey = new SecretKeySpec(key, KEY_ALGORITHM);
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, aesKey);
            return cipher.doFinal(text);
        } catch (Exception e) {
            e.printStackTrace();
            throw new GenericException(e);
        }
    }

    /**
     * 解密
     */
    public static byte[] decrypt(byte[] text, byte[] key) {
        try {
            SecretKeySpec aesKey = new SecretKeySpec(key, KEY_ALGORITHM);
            Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, aesKey);
            return cipher.doFinal(text);
        } catch (Exception e) {
            e.printStackTrace();
            throw new GenericException(e);
        }
    }
}
