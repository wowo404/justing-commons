package org.justing.commons.util.crypto;

import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;
import org.justing.commons.util.BytesUtil;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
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
    private static MessageDigest messageDigest;

    static {
        try {
            //信息摘要是安全的单向哈希函数，它接收任意大小的数据，并输出固定长度的哈希值
            messageDigest = MessageDigest.getInstance(ALGORITHM);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new CommonException(CommonCodeEnum.INIT_MD5_ERROR);
        }
    }

    /**
     * 对字符串进行MD5加密
     * @param content
     * @return 签名的base64字符串表示
     */
    public static String encrypt(String content) {
        return encrypt(content.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 对字节数组进行MD5加密
     * @param bytes
     * @return 签名的base64字符串表示
     */
    public static String encrypt(byte[] bytes) {
        // 把密文转换成base64的字符串形式
        return Base64.getEncoder().encodeToString(encryptToBytes(bytes));
    }

    /**
     * 对字符串进行MD5加密
     * @param content
     * @return 签名的16进制字符串（小写）表示
     */
    public static String encryptToHexLow(String content) {
        return encryptToHexLow(content.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 对字节数组进行MD5加密
     * @param bytes
     * @return 签名的16进制字符串表示
     */
    public static String encryptToHexLow(byte[] bytes) {
        // 把密文转换成base64的字符串形式
        return BytesUtil.bytesToHexLow(encryptToBytes(bytes));
    }

    /**
     * 对字节数组进行MD5加密
     * @param bytes
     * @return 签名的字节数组
     */
    public static byte[] encryptToBytes(byte[] bytes){
        ByteBuffer buffer = ByteBuffer.wrap(bytes);
        //MessageDigest对象通过使用 update方法处理数据， 使用指定的byte数组更新摘要
        messageDigest.update(buffer);
        // 摘要更新之后，通过调用digest（）执行哈希计算，获得密文
        return messageDigest.digest();
    }

    /**
     * 获取文件的MD5签名
     * @param filePath
     * @return 签名的base64字符串表示
     */
    public static String getFileSignBase64(String filePath) {
        return getFileSignBase64(new File(filePath));
    }

    /**
     * 获取文件的MD5签名
     * @param file
     * @return 签名的base64字符串表示
     */
    public static String getFileSignBase64(File file) {
        byte[] digest = getFileSignBytes(file);
        return Base64.getEncoder().encodeToString(digest);
    }

    /**
     * 获取文件的MD5签名
     * @param filePath
     * @return 签名的16进制字符串（小写）表示
     */
    public static String getFileSignHexLow(String filePath){
        return getFileSignHexLow(new File(filePath));
    }

    /**
     * 获取文件的MD5签名
     * @param file
     * @return 签名的16进制字符串（小写）表示
     */
    public static String getFileSignHexLow(File file){
        byte[] bytes = getFileSignBytes(file);
        return BytesUtil.bytesToHexLow(bytes);
    }

    /**
     * 获取文件的MD5签名
     * @param file
     * @return 签名的字节数组
     */
    public static byte[] getFileSignBytes(File file){
        try (FileInputStream in = new FileInputStream(file)) {
            FileChannel ch = in.getChannel();
            MappedByteBuffer byteBuffer = ch.map(FileChannel.MapMode.READ_ONLY, 0, file.length());
            messageDigest.update(byteBuffer);
            return messageDigest.digest();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            throw new CommonException(e);
        } catch (IOException e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

}
