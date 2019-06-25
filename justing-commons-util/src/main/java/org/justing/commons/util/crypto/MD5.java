package org.justing.commons.util.crypto;

import org.justing.commons.exception.CommonException;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/**
 * MD5消息摘要算法（英语：MD5 Message-Digest Algorithm），一种被广泛使用的密码散列函数，
 * 可以产生出一个128位（16字节）的散列值（hash value），用于确保信息传输完整一致。
 * MD5由美国密码学家罗纳德·李维斯特（Ronald Linn Rivest）设计，于1992年公开，用以取代MD4算法。
 */
public class MD5 {

    public static final String ALGORITHM = "MD5";
    public static final String CHARSET = "UTF-8";

    public static String encrypt(String content) {
        try {
            //信息摘要是安全的单向哈希函数，它接收任意大小的数据，并输出固定长度的哈希值
            MessageDigest messageDigest = MessageDigest.getInstance(ALGORITHM);
            //MessageDigest对象通过使用 update方法处理数据， 使用指定的byte数组更新摘要
            ByteBuffer buffer = ByteBuffer.wrap(content.getBytes(CHARSET));
            messageDigest.update(buffer);
            // 摘要更新之后，通过调用digest（）执行哈希计算，获得密文
            byte[] digest = messageDigest.digest();
            // 把密文转换成十六进制的字符串形式
            return Base64.getEncoder().encodeToString(digest);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new CommonException(e);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

}
