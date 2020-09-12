package org.justing.commons.util.crypto;

import org.justing.commons.exception.CommonException;

import javax.xml.bind.annotation.adapters.HexBinaryAdapter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SHA {

    private static final String SHA = "SHA";
    private static final String SHA256 = "SHA-256";
    private static final String SHA384 = "SHA-384";
    private static final String SHA512 = "SHA-512";

    public static String sha1(String data){
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        return encode(bytes, SHA);
    }

    public static String sha256(String data){
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        return encode(bytes, SHA256);
    }

    public static String sha384(String data){
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        return encode(bytes, SHA384);
    }

    public static String sha512(String data){
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        return encode(bytes, SHA512);
    }

    public static String encode(byte[] data, String algorithm)  {
        // 初始化MessageDigest,SHA即SHA-1的简称
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance(algorithm);
        } catch (NoSuchAlgorithmException e) {
            throw new CommonException(e);
        }
        // 执行摘要方法
        byte[] digest = md.digest(data);
        return new HexBinaryAdapter().marshal(digest);
    }

}
