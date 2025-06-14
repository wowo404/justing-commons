package org.justing.commons.util.crypto;

/*
 --------------------------------------------**********--------------------------------------------

 该算法于1977年由美国麻省理工学院MIT(Massachusetts Institute of Technology)的Ronal Rivest，Adi Shamir和Len Adleman
 三位年轻教授提出，并以三人的姓氏Rivest，Shamir和Adlernan命名为RSA算法，是一个支持变长密钥的公共密钥算法，需要加密的文件快的长度也是可变的!

 所谓RSA加密算法，是世界上第一个非对称加密算法，也是数论的第一个实际应用。它的算法如下：

 1.找两个非常大的质数p和q（通常p和q都有155十进制位或都有512十进制位）并计算n=pq，k=(p-1)(q-1)。

 2.将明文编码成整数M，保证M不小于0但是小于n。

 3.任取一个整数e，保证e和k互质，而且e不小于0但是小于k。加密钥匙（称作公钥）是(e, n)。

 4.找到一个整数d，使得ed除以k的余数是1（只要e和n满足上面条件，d肯定存在）。解密钥匙（称作密钥）是(d, n)。

 加密过程： 加密后的编码C等于M的e次方除以n所得的余数。

 解密过程： 解密后的编码N等于C的d次方除以n所得的余数。

 只要e、d和n满足上面给定的条件。M等于N。

 --------------------------------------------**********--------------------------------------------
 */

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.justing.commons.exception.CommonException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class RSA {

    private static final String ALGORITHM = "RSA";
    /**
     * 签名算法
     * 标准名称见文档：<a href="https://docs.oracle.com/javase/8/docs/technotes/guides/security/StandardNames.html">...</a>
     */
    public static final String SIGNATURE_ALGORITHM = "SHA1WithRSA";
    private static final int ENCRYPT_SEGMENT_SIZE = 245;
    private static final int DECRYPT_SEGMENT_SIZE = 256;

    /**
     * 生成公钥、私钥对，使用base64编码
     *
     * @param keySize 512-2048
     */
    public static KeyPairInfo getKeyPair(int keySize) {
        KeyPairGenerator keyPairGen;
        try {
            keyPairGen = KeyPairGenerator.getInstance(ALGORITHM);
        } catch (NoSuchAlgorithmException e) {
            throw new CommonException(e);
        }
        // 初始化密钥对生成器，密钥大小一般要大于1024位，
        keyPairGen.initialize(keySize);
        // 生成一个密钥对，保存在keyPair中
        KeyPair keyPair = keyPairGen.generateKeyPair();
        // 得到私钥
        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
        // 得到公钥
        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
        // 公钥
        String publicKeyString = Base64.getEncoder().encodeToString(publicKey.getEncoded());
        // 私钥
        String privateKeyString = Base64.getEncoder().encodeToString(privateKey.getEncoded());
        return new KeyPairInfo(publicKeyString, privateKeyString, keySize);
    }

    /**
     * 获取公钥对象
     */
    private static PublicKey getPublicKey(String publicKeyBase64) throws NoSuchAlgorithmException, InvalidKeySpecException {
        X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(Base64.getDecoder().decode(publicKeyBase64));
        KeyFactory keyFactory = KeyFactory.getInstance(ALGORITHM);
        return keyFactory.generatePublic(x509EncodedKeySpec);
    }

    /**
     * 获取私钥对象
     */
    private static PrivateKey getPrivateKey(String privateKeyBase64) throws NoSuchAlgorithmException, InvalidKeySpecException {
        PKCS8EncodedKeySpec pkcs8EncodedKeySpec = new PKCS8EncodedKeySpec(Base64.getDecoder().decode(privateKeyBase64));
        KeyFactory keyFactory = KeyFactory.getInstance(ALGORITHM);
        return keyFactory.generatePrivate(pkcs8EncodedKeySpec);
    }

    /**
     * 使用公钥加密
     * 默认使用分段加密
     *
     * @param content         待加密内容
     * @param publicKeyBase64 公钥 base64 编码
     * @return 经过 base64 编码后的字符串
     */
    public static String encrypt(String content, String publicKeyBase64) {
        return encrypt(content, publicKeyBase64, ENCRYPT_SEGMENT_SIZE);
    }

    /**
     * 使用公钥加密（分段加密）
     *
     * @param content         待加密内容
     * @param publicKeyBase64 公钥 base64 编码
     * @param segmentSize     分段大小,一般小于
     *                        keySize/8（段小于等于0时，将不使用分段加密）
     * @return 经过 base64 编码后的字符串
     */
    public static String encrypt(String content, String publicKeyBase64, int segmentSize) {
        byte[] srcBytes;
        srcBytes = content.getBytes(StandardCharsets.UTF_8);
        return Base64.getEncoder().encodeToString(encryptToBytes(srcBytes, publicKeyBase64, segmentSize));
    }

    public static byte[] encryptToBytes(byte[] data, String publicKeyBase64) {
        return encryptToBytes(data, publicKeyBase64, ENCRYPT_SEGMENT_SIZE);
    }

    public static byte[] encryptToBytes(byte[] data, String publicKeyBase64, int segmentSize) {
        PublicKey publicKey;
        try {
            publicKey = getPublicKey(publicKeyBase64);
            return encrypt(data, publicKey, segmentSize);
        } catch (Exception e) {
            throw new CommonException(e);
        }
    }

    /**
     * 分段加密
     *
     * @param data        密文
     * @param key         加密秘钥
     * @param segmentSize 分段大小，<=0 不分段
     */
    private static byte[] encrypt(byte[] data, Key key, int segmentSize) throws NoSuchPaddingException, NoSuchAlgorithmException,
            InvalidKeyException, IllegalBlockSizeException, BadPaddingException, IOException {
        // Cipher负责完成加密或解密工作
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        // 根据公钥，对Cipher对象进行初始化
        cipher.init(Cipher.ENCRYPT_MODE, key);
        byte[] resultBytes;
        if (segmentSize > 0) {
            resultBytes = cipherDoFinal(cipher, data, segmentSize); // 分段加密
        } else {
            resultBytes = cipher.doFinal(data);
        }
        return resultBytes;
    }

    /**
     * 分段大小
     */
    private static byte[] cipherDoFinal(Cipher cipher, byte[] srcBytes, int segmentSize)
            throws IllegalBlockSizeException, BadPaddingException, IOException {
        if (segmentSize <= 0)
            throw new IllegalArgumentException("分段大小必须大于0");
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int inputLen = srcBytes.length;
        int offSet = 0;
        byte[] cache;
        int i = 0;
        // 对数据分段解密
        while (inputLen - offSet > 0) {
            if (inputLen - offSet > segmentSize) {
                cache = cipher.doFinal(srcBytes, offSet, segmentSize);
            } else {
                cache = cipher.doFinal(srcBytes, offSet, inputLen - offSet);
            }
            out.write(cache, 0, cache.length);
            i++;
            offSet = i * segmentSize;
        }
        byte[] data = out.toByteArray();
        out.close();
        return data;
    }

    /**
     * 使用私钥解密
     * 默认使用分段解密
     *
     * @param base64Content    待加密内容,base64 编码
     * @param privateKeyBase64 私钥 base64 编码
     */
    public static String decrypt(String base64Content, String privateKeyBase64) {
        return decrypt(base64Content, privateKeyBase64, DECRYPT_SEGMENT_SIZE);
    }

    /**
     * 使用私钥解密（分段解密）
     *
     * @param base64Content    待加密内容,base64 编码
     * @param privateKeyBase64 私钥 base64 编码
     * @param segmentSize      分段大小
     */
    public static String decrypt(String base64Content, String privateKeyBase64, int segmentSize) {
        byte[] data = Base64.getDecoder().decode(base64Content);
        byte[] bytes = decryptToByte(data, privateKeyBase64, segmentSize);
        return new String(bytes);
    }

    public static byte[] decryptToByte(byte[] data, String privateKeyBase64) {
        return decryptToByte(data, privateKeyBase64, DECRYPT_SEGMENT_SIZE);
    }

    public static byte[] decryptToByte(byte[] data, String privateKeyBase64, int segmentSize) {
        try {
            PrivateKey privateKey = getPrivateKey(privateKeyBase64);
            return decrypt(data, privateKey, segmentSize);
        } catch (Exception e) {
            throw new CommonException(e);
        }
    }

    /**
     * 分段解密
     *
     * @param srcBytes    密文
     * @param key         解密秘钥
     * @param segmentSize 分段大小（小于等于0不分段）
     */
    private static byte[] decrypt(byte[] srcBytes, Key key, int segmentSize) throws NoSuchPaddingException, NoSuchAlgorithmException,
            InvalidKeyException, IllegalBlockSizeException, BadPaddingException, IOException {
        // 用私钥解密
        // Cipher负责完成加密或解密工作
        Cipher deCipher = Cipher.getInstance(ALGORITHM);
        // 根据公钥，对Cipher对象进行初始化
        deCipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decBytes;// deCipher.doFinal(srcBytes);
        if (segmentSize > 0)
            decBytes = cipherDoFinal(deCipher, srcBytes, segmentSize); // 分段加密
        else
            decBytes = deCipher.doFinal(srcBytes);

        return decBytes;
    }

    /**
     * <p>用私钥对信息生成数字签名，签名算法使用SHA1withRSA</p>
     *
     * @param data       待生成签名的数据
     * @param privateKey 私钥(BASE64编码)
     * @return base64编码后的字符串
     */
    public static String sign(String data, String privateKey) {
        return sign(data.getBytes(StandardCharsets.UTF_8), privateKey);
    }

    public static String sign(byte[] data, String privateKey) {
        return sign(data, privateKey, SIGNATURE_ALGORITHM);
    }

    public static String sign(byte[] data, String privateKey, String signatureAlgorithm) {
        try {
            PrivateKey privateK = getPrivateKey(privateKey);
            Signature signature = Signature.getInstance(signatureAlgorithm);
            signature.initSign(privateK);
            signature.update(data);
            return Base64.getEncoder().encodeToString(signature.sign());
        } catch (Exception e) {
            throw new CommonException(e);
        }
    }

    /**
     * <p>校验数字签名，签名算法使用SHA1withRSA</p>
     *
     * @param data      待验证签名的数据
     * @param publicKey 公钥(BASE64编码)
     * @param sign      数字签名
     */
    public static boolean verify(String data, String publicKey, String sign) {
        return verify(data.getBytes(StandardCharsets.UTF_8), publicKey, sign);
    }

    public static boolean verify(byte[] data, String publicKey, String sign) {
        return verify(data, publicKey, sign, SIGNATURE_ALGORITHM);
    }

    public static boolean verify(byte[] data, String publicKey, String sign, String signatureAlgorithm) {
        try {
            PublicKey publicK = getPublicKey(publicKey);
            Signature signature = Signature.getInstance(signatureAlgorithm);
            signature.initVerify(publicK);
            signature.update(data);
            return signature.verify(Base64.getDecoder().decode(sign));
        } catch (Exception e) {
            throw new CommonException(e);
        }
    }

    /**
     * 秘钥对
     */
    @AllArgsConstructor
    @Setter
    @Getter
    public static class KeyPairInfo {
        String publicKey;
        String privateKey;
        int keySize = 0;

    }

}