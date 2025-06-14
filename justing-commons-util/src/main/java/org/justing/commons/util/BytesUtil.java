package org.justing.commons.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * 引用网址：<a href="https://www.jianshu.com/p/1a53a97af542">...</a>
 * <p>
 * 字节流十六进制数据协议解析 工具类 字节数组转换工具类
 * 2019/1/10 10:28
 */
public class BytesUtil {

    public static final String GBK = "GBK";
    public static final String UTF8 = "utf-8";
    public static final String HEX_BASE = "0123456789ABCDEF";
    private static final char[] HEX_HIGH_VOCABLE = {'0', '1', '2', '3', '4', '5', '6',
            '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final char[] HEX_LOW_VOCABLE = {'0', '1', '2', '3', '4', '5', '6',
            '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /**
     * 将short整型数值转换为字节数组
     *
     * @return 返回的字节数组长度为2
     */
    public static byte[] getBytes(short data) {
        byte[] bytes = new byte[2];
        bytes[0] = (byte) ((data & 0xff00) >> 8);
        bytes[1] = (byte) (data & 0xff);
        return bytes;
    }

    /**
     * 将char转换为字节数组
     *
     * @return 返回的字节数组长度为2
     */
    public static byte[] getBytes(char data) {
        byte[] bytes = new byte[2];
        bytes[0] = (byte) (data >> 8);
        bytes[1] = (byte) (data);
        return bytes;
    }

    /**
     * 将boolean转换为字节数组
     *
     * @return 返回的字节数组长度为1，true为1，false为0对应的字节
     */
    public static byte[] getBytes(boolean data) {
        byte[] bytes = new byte[1];
        bytes[0] = (byte) (data ? 1 : 0);
        return bytes;
    }

    /**
     * 将int转换为字节数组
     *
     * @return 返回的字节数组长度为4
     */
    public static byte[] getBytes(int data) {
        byte[] bytes = new byte[4];
        bytes[0] = (byte) ((data & 0xff000000) >> 24);
        bytes[1] = (byte) ((data & 0xff0000) >> 16);
        bytes[2] = (byte) ((data & 0xff00) >> 8);
        bytes[3] = (byte) (data & 0xff);
        return bytes;
    }

    /**
     * 将long转换为字节数组
     *
     * @return 返回的字节数组长度为8
     */
    public static byte[] getBytes(long data) {
        byte[] bytes = new byte[8];
        bytes[0] = (byte) ((data >> 56) & 0xff);
        bytes[1] = (byte) ((data >> 48) & 0xff);
        bytes[2] = (byte) ((data >> 40) & 0xff);
        bytes[3] = (byte) ((data >> 32) & 0xff);
        bytes[4] = (byte) ((data >> 24) & 0xff);
        bytes[5] = (byte) ((data >> 16) & 0xff);
        bytes[6] = (byte) ((data >> 8) & 0xff);
        bytes[7] = (byte) (data & 0xff);
        return bytes;
    }

    /**
     * 将float转换为字节数组
     *
     * @return 返回的字节数组长度为4
     */
    public static byte[] getBytes(float data) {
        int intBits = Float.floatToIntBits(data);
        return getBytes(intBits);
    }

    /**
     * 将double转换为字节数组
     *
     * @return 返回的字节数组长度为8
     */
    public static byte[] getBytes(double data) {
        long intBits = Double.doubleToLongBits(data);
        return getBytes(intBits);
    }

    /**
     * 将字符串按照charsetName编码格式的字节数组
     *
     * @param data        字符串
     * @param charsetName 编码格式
     */
    public static byte[] getBytes(String data, String charsetName) {
        Charset charset = Charset.forName(charsetName);
        return data.getBytes(charset);
    }

    /**
     * 将字符串按照GBK编码格式的字节数组
     */
    public static byte[] getGBKBytes(String data) {
        return getBytes(data, GBK);
    }

    /**
     * 将字符串按照GBK编码格式的字节数组
     */
    public static byte[] getUTF8Bytes(String data) {
        return getBytes(data, UTF8);
    }

    /**
     * 将字节数组第0字节转换为boolean
     */
    public static boolean getBoolean(byte[] bytes) {
        return getBoolean(bytes, 0);
    }

    /**
     * 将字节数组的第index字节转换为boolean
     */
    public static boolean getBoolean(byte[] bytes, int index) {
        check(bytes, index);
        return bytes[index] == 1;
    }

    /**
     * 将字节数组前2字节转换为short
     */
    public static short getShort(byte[] bytes) {
        return getShort(bytes, 0);
    }

    /**
     * 将字节数组从startIndex开始的2个字节转换为short
     */
    public static short getShort(byte[] bytes, int startIndex) {
        check(bytes, startIndex);
        return (short) ((0xff00 & (bytes[startIndex] << 8)) | (0xff & bytes[startIndex + 1]));
    }

    /**
     * 将字节数组前2字节转换为char
     */
    public static char getChar(byte[] bytes) {
        return getChar(bytes, 0);
    }

    /**
     * 将字节数组从startIndex开始的2个字节转换为char
     */
    public static char getChar(byte[] bytes, int startIndex) {
        check(bytes, startIndex);
        return (char) ((0xff00 & (bytes[startIndex] << 8)) | (0xff & bytes[startIndex + 1]));
    }

    /**
     * 将字节数组前4字节转换为int
     */
    public static int getInt(byte[] bytes) {
        return getInt(bytes, 0);
    }

    /**
     * 将字节数组从startIndex开始的4个字节转换为int
     */
    public static int getInt(byte[] bytes, int startIndex) {
        check(bytes, startIndex);
        return (0xff000000 & (bytes[startIndex] << 24)
                | (0xff0000 & (bytes[startIndex + 1] << 16))
                | (0xff00 & (bytes[startIndex + 2] << 8))
                | (0xff & bytes[startIndex + 3]));
    }

    /**
     * 将字节数组前8字节转换为long
     */
    public static long getLong(byte[] bytes) {
        return getLong(bytes, 0);
    }

    /**
     * 将字节数组从startIndex开始的8个字节转换为long
     */
    public static long getLong(byte[] bytes, int startIndex) {
        check(bytes, startIndex);
        return (0xff00000000000000L & ((long) bytes[startIndex] << 56)
                | (0xff000000000000L & ((long) bytes[startIndex + 1] << 48))
                | (0xff0000000000L & ((long) bytes[startIndex + 2] << 40))
                | (0xff00000000L & ((long) bytes[startIndex + 3] << 32))
                | (0xff000000L & ((long) bytes[startIndex + 4] << 24))
                | (0xff0000L & ((long) bytes[startIndex + 5] << 16))
                | (0xff00L & ((long) bytes[startIndex + 6] << 8))
                | (0xffL & (long) bytes[startIndex + 7]));
    }

    /**
     * 将字节数组前4字节转换为float
     */
    public static float getFloat(byte[] bytes) {
        return getFloat(bytes, 0);
    }

    /**
     * 将字节数组从startIndex开始的4个字节转换为float
     */
    public static float getFloat(byte[] bytes, int startIndex) {
        check(bytes, startIndex);
        byte[] result = new byte[4];
        System.arraycopy(bytes, startIndex, result, 0, 4);
        return Float.intBitsToFloat(getInt(result));
    }

    /**
     * 将字节数组前8字节转换为double
     */
    public static double getDouble(byte[] bytes) {
        return getDouble(bytes, 0);
    }

    /**
     * 将字节数组从startIndex开始的8个字节转换为double
     */
    public static double getDouble(byte[] bytes, int startIndex) {
        check(bytes, startIndex);
        byte[] result = new byte[8];
        System.arraycopy(bytes, startIndex, result, 0, 8);
        long l = getLong(result);
        return Double.longBitsToDouble(l);
    }

    /**
     * 将charsetName编码格式的字节数组转换为字符串
     */
    public static String getString(byte[] bytes, String charsetName) {
        return new String(bytes, Charset.forName(charsetName));
    }

    /**
     * 将GBK编码格式的字节数组转换为字符串
     */
    public static String getGBKString(byte[] bytes) {
        return getString(bytes, GBK);
    }

    /**
     * 将UTF-8编码格式的字节数组转换为字符串
     */
    public static String getUTF8String(byte[] bytes) {
        return getString(bytes, UTF8);
    }

    /**
     * 字节数组转16进制字符串
     */
    public static String bytesToHexHigh(byte[] bytes) {
        return bytesToHexHigh(bytes, bytes.length);
    }

    /**
     * 字节数组转16进制字符串
     */
    public static String bytesToHexLow(byte[] bytes) {
        return bytesToHexLow(bytes, bytes.length);
    }

    /**
     * 字节数组取前len个字节转16进制字符串
     */
    public static String bytesToHexHigh(byte[] bytes, int len) {
        return bytesToHexHigh(bytes, 0, len);
    }

    /**
     * 字节数组取前len个字节转16进制字符串
     */
    public static String bytesToHexLow(byte[] bytes, int len) {
        return bytesToHexLow(bytes, 0, len);
    }

    /**
     * 字节数组从startIndex开始取len个字节转16进制字符串
     */
    public static String bytesToHexHigh(byte[] bytes, int startIndex, int len) {
        check(bytes, startIndex, len);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            byte b = bytes[startIndex + i];
            sb.append(byteToHexHigh(b));
        }
        return sb.toString();
    }

    /**
     * 字节数组从startIndex开始取len个字节转16进制字符串
     */
    public static String bytesToHexLow(byte[] bytes, int startIndex, int len) {
        check(bytes, startIndex, len);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            byte b = bytes[startIndex + i];
            sb.append(byteToHexLow(b));
        }
        return sb.toString();
    }

    /**
     * 字节转16进制字符串，大写字母表示方式
     */
    public static String byteToHexHigh(byte b) {
        int high = (b >> 4) & 0x0f;
        int low = b & 0x0f;
        return String.valueOf(HEX_HIGH_VOCABLE[high]) +
                HEX_HIGH_VOCABLE[low];
    }

    /**
     * 字节转16进制字符串，小写字母表示方式
     */
    public static String byteToHexLow(byte b) {
        int high = (b >> 4) & 0x0f;
        int low = b & 0x0f;
        return String.valueOf(HEX_LOW_VOCABLE[high]) +
                HEX_LOW_VOCABLE[low];
    }

    /**
     * 将字节数组转换为二进制字符串
     *
     * @return 由0和1组成的二进制字符串
     */
    public static String bytesToBinaryString(byte[] items) {
        assert items != null;
        StringBuilder buf = new StringBuilder();
        for (byte item : items) {
            buf.append(byteToBinaryString(item));
        }
        return buf.toString();
    }

    /**
     * 将字节转换为二进制字符串
     *
     * @return 由0和1组成的二进制字符串
     */
    public static String byteToBinaryString(byte item) {
        byte a = item;
        StringBuilder buf = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            buf.insert(0, a % 2);
            a = (byte) (a >> 1);
        }
        return buf.toString();
    }

    /**
     * 把字节数组转化为整型数据，不足4个字节则在高位补充0，大于4个字节则只取前4个
     * 例如：byte[] data = new byte[]{1,2};转换后int数据的字节分布如下：00000000 00000000 00000001 00000010，函数返回258
     *
     * @param data 需要进行转换的字节数组
     * @return 字节数组所表示整型值的大小
     */
    public static int bytesToIntAndFillWithZero(byte[] data) {
        assert data != null;
        byte[] real;
        if (data.length == 1) {
            real = new byte[]{0, 0, 0, data[0]};
        } else if (data.length == 2) {
            real = new byte[]{0, 0, data[0], data[1]};
        } else if (data.length == 3) {
            real = new byte[]{0, data[0], data[1], data[2]};
        } else {
            real = data;
        }
        return getInt(real);
    }

    /**
     * 16进制字符串转实际字符串
     * 每两位字符转成一个实际字符
     */
    public static String hexStringToRealString(String hexString) {
        assert hexString != null;
        if (hexString.isEmpty() || hexString.length() % 2 != 0) {
            throw new IllegalArgumentException("Argument hexString mod 2 must equal 0.");
        }
        hexString = hexString.replace(" ", "");
        byte[] baKeyword = new byte[hexString.length() / 2];
        for (int i = 0; i < baKeyword.length; i++) {
            baKeyword[i] = (byte) (0xff & Integer.parseInt(hexString.substring(i * 2, i * 2 + 2), 16));
        }
        return new String(baKeyword, StandardCharsets.UTF_8);
    }

    /**
     * 将16进制表示的字符串转换成字节数组
     */
    public static byte[] hexStringToBytes(String hexString) {
        assert hexString != null;
        if (hexString.isEmpty() || hexString.length() % 2 != 0) {
            throw new IllegalArgumentException("Argument hexText mod 2 must equal 0.");
        }
        // toUpperCase将字符串中的所有字符转换为大写
        hexString = hexString.toUpperCase();
        int length = hexString.length() / 2;
        // toCharArray将此字符串转换为一个新的字符数组。
        char[] hexChars = hexString.toCharArray();
        byte[] d = new byte[length];
        for (int i = 0; i < length; i++) {
            int pos = i * 2;
            d[i] = (byte) (charToByte(hexChars[pos]) << 4 | charToByte(hexChars[pos + 1]));
        }
        return d;
    }

    /**
     * 返回在指定字符的第一个发生的字符串中的索引，即返回匹配字符
     */
    public static byte charToByte(char c) {
        return (byte) HEX_BASE.indexOf(c);
    }

    private static void check(byte[] bytes, int startIndex) {
        assert bytes != null;
        if (startIndex > bytes.length) {
            throw new IllegalArgumentException("Argument startIndex can't great than bytes array's length");
        }
    }

    private static void check(byte[] bytes, int startIndex, int len) {
        assert bytes != null;
        if (startIndex > bytes.length) {
            throw new IllegalArgumentException("Argument startIndex can't great than bytes array's length.");
        }
        if ((startIndex + len) > bytes.length) {
            throw new IllegalArgumentException("Argument len add startIndex can't great than bytes array's length.");
        }
    }

}
