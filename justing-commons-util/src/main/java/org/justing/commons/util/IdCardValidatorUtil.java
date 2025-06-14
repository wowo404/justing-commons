package org.justing.commons.util;

import lombok.Getter;
import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;

import java.util.regex.Pattern;

@Getter
public class IdCardValidatorUtil {

    /**
     * 省，直辖市代码表： { 11:"北京",12:"天津",13:"河北",14:"山西",15:"内蒙古",
     * 21:"辽宁",22:"吉林",23:"黑龙江",31:"上海",32:"江苏",
     * 33:"浙江",34:"安徽",35:"福建",36:"江西",37:"山东",41:"河南",
     * 42:"湖北",43:"湖南",44:"广东",45:"广西",46:"海南",50:"重庆",
     * 51:"四川",52:"贵州",53:"云南",54:"西藏",61:"陕西",62:"甘肃",
     * 63:"青海",64:"宁夏",65:"新疆",71:"台湾",81:"香港",82:"澳门",91:"国外"}
     */
    private static final String[][] codeAndProvince = {{"11", "北京"}, {"12", "天津"},
            {"13", "河北"}, {"14", "山西"}, {"15", "内蒙古"}, {"21", "辽宁"},
            {"22", "吉林"}, {"23", "黑龙江"}, {"31", "上海"}, {"32", "江苏"},
            {"33", "浙江"}, {"34", "安徽"}, {"35", "福建"}, {"36", "江西"},
            {"37", "山东"}, {"41", "河南"}, {"42", "湖北"}, {"43", "湖南"},
            {"44", "广东"}, {"45", "广西"}, {"46", "海南"}, {"50", "重庆"},
            {"51", "四川"}, {"52", "贵州"}, {"53", "云南"}, {"54", "西藏"},
            {"61", "陕西"}, {"62", "甘肃"}, {"63", "青海"}, {"64", "宁夏"},
            {"65", "新疆"}, {"71", "台湾"}, {"81", "香港"}, {"82", "澳门"},
            {"91", "国外"}};

    private static final String[] provinceCode = {"11", "12", "13", "14", "15", "21", "22",
            "23", "31", "32", "33", "34", "35", "36", "37", "41", "42", "43",
            "44", "45", "46", "50", "51", "52", "53", "54", "61", "62", "63",
            "64", "65", "71", "81", "82", "91"};

    // 每位加权因子
    private static final int[] power = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};

    // 第18位校检码
    private static final String[] verifyCode = {"1", "0", "X", "9", "8", "7", "6", "5", "4", "3", "2"};

    /**
     * 验证所有的身份证的合法性
     */
    public static boolean validate(String idCard) {
        if (null == idCard || idCard.isEmpty()) {
            return false;
        }
        if (idCard.length() == 15) {
            idCard = convert15IdCardTo18IdCard(idCard);
        }
        return validate18IdCard(idCard);
    }

    /**
     * <p>
     * 判断18位身份证的合法性
     * </p>
     * 根据〖中华人民共和国国家标准GB11643-1999〗中有关公民身份号码的规定，公民身份号码是特征组合码，由十七位数字本体码和一位数字校验码组成。
     * 排列顺序从左至右依次为：六位数字地址码，八位数字出生日期码，三位数字顺序码和一位数字校验码。
     * <p>
     * 顺序码: 表示在同一地址码所标识的区域范围内，对同年、同月、同 日出生的人编定的顺序号，顺序码的奇数分配给男性，偶数分配 给女性。
     * </p>
     * <p>
     * 1.前1、2位数字表示：所在省份的代码；
     * 2.第3、4位数字表示：所在城市的代码；
     * 3.第5、6位数字表示：所在区县的代码；
     * 4.第7~14位数字表示：出生年、月、日；
     * 5.第15、16位数字表示：所在地的派出所的代码；
     * 6.第17位数字表示性别：奇数表示男性，偶数表示女性；
     * 7.第18位数字是校检码：也有的说是个人信息码，一般是随计算机的随机产生，用来检验身份证的正确性。校检码可以是0~9的数字，有时也用x表示。
     * </p>
     * <p>
     * 第十八位数字(校验码)的计算方法为： 1.将前面的身份证号码17位数分别乘以不同的系数。从第一位到第十七位的系数分别为：7 9 10 5 8 4
     * 2 1 6 3 7 9 10 5 8 4 2
     * </p>
     * <p>
     * 2.将这17位数字和系数相乘的结果相加。
     * </p>
     * <p>
     * 3.用加出来和除以11，看余数是多少？
     * </p>
     * 4.余数只可能有0 1 2 3 4 5 6 7 8 9 10这11个数字。其分别对应的最后一位身份证的号码为1 0 X 9 8 7 6 5 4 3 2。
     * <p>
     * 5.通过上面得知如果余数是2，就会在身份证的第18位数字上出现罗马数字的Ⅹ。如果余数是10，身份证的最后一位号码就是2。
     * </p>
     */
    public static boolean validate18IdCard(String idCard) {
        // 非18位为假
        if (null == idCard || idCard.length() != 18) {
            return false;
        }
        // 获取前17位
        String idCard17 = idCard.substring(0, 17);
        // 获取第18位
        String idCard18Code = idCard.substring(17, 18);
        // 是否都为数字
        if (isNotDigital(idCard17)) {
            return false;
        }
        char[] c = idCard17.toCharArray();
        int[] bit = convertCharToInt(c);
        int sum17 = getPowerSum(bit);

        // 将和值与11取模得到余数进行校验码判断
        String checkCode = getCheckCodeBySum(sum17);
        // 将身份证的第18位和算出来的校码进行匹配，不相等就为假
        return idCard18Code.equalsIgnoreCase(checkCode);
    }

    /**
     * 验证15位身份证的合法性,该方法验证不准确，最好是将15转为18位后再判断，该类中已提供。
     */
    public boolean validate15IdCard(String idCard) {
        // 非15位为假
        if (null == idCard || idCard.length() != 15 || isNotDigital(idCard)) {
            return false;
        }
        String provinceId = idCard.substring(0, 2);
        String birthday = "19" + idCard.substring(6, 12);

        // 判断是否为合法的省份
        boolean flag = false;
        for (String id : provinceCode) {
            if (id.equals(provinceId)) {
                flag = true;
                break;
            }
        }
        if (!flag) {
            return false;
        }
        try {
            DateFormatUtil.parse(birthday, "yyyyMMdd");
        } catch (Exception e) {
            return false;
        }
        return true;
    }

    /**
     * 将15位的身份证转成18位身份证
     */
    public static String convert15IdCardTo18IdCard(String idCard) {
        // 非15位身份证
        if (idCard.length() != 15 || isNotDigital(idCard)) {
            throw new CommonException(CommonCodeEnum.INVALID_ID_CARD_15, idCard);
        }
        // 获取出生年月日：dddddd yymmdd xx p
        //1999年颁布了新法规，之后使用的是18位身份证号
        String birthYear = "19" + idCard.substring(6, 8);
        String idcard17 = idCard.substring(0, 6) + birthYear + idCard.substring(8);

        // 将字符数组转为整型数组
        int[] bit = convertCharToInt(idcard17.toCharArray());
        int sum17 = getPowerSum(bit);

        // 获取和值与11取模得到余数进行校验码
        String checkCode = getCheckCodeBySum(sum17);
        // 将前17位与第18位校验码拼接
        idcard17 += checkCode;
        return idcard17;
    }

    /**
     * 15位和18位身份证号码的基本数字和位数验校
     */
    public boolean isIdCard(String idCard) {
        return idCard != null && !idCard.isEmpty() && Pattern.matches(
                "(^\\d{15}$)|(\\d{17}(?:\\d|x|X)$)", idCard);
    }

    /**
     * 数字验证
     */
    public static boolean isNotDigital(String str) {
        return str == null || str.isEmpty() || !str.matches("^[0-9]*$");
    }

    /**
     * 将身份证的每位和对应位的加权因子相乘之后，再得到和值
     */
    public static int getPowerSum(int[] bit) {

        int sum = 0;

        if (power.length != bit.length) {
            return sum;
        }

        for (int i = 0; i < bit.length; i++) {
            for (int j = 0; j < power.length; j++) {
                if (i == j) {
                    sum = sum + bit[i] * power[j];
                }
            }
        }
        return sum;
    }

    /**
     * 将和值与11取模得到余数进行校验码判断
     *
     * @return 校验位
     */
    public static String getCheckCodeBySum(int sum17) {
        switch (sum17 % 11) {
            case 10:
                return "2";
            case 9:
                return "3";
            case 8:
                return "4";
            case 7:
                return "5";
            case 6:
                return "6";
            case 5:
                return "7";
            case 4:
                return "8";
            case 3:
                return "9";
            case 2:
                return "x";
            case 1:
                return "0";
            case 0:
                return "1";
        }
        throw new CommonException(CommonCodeEnum.NEVER_HAPPEN);
    }

    /**
     * 将字符数组转为整型数组
     */
    public static int[] convertCharToInt(char[] c) {
        int[] a = new int[c.length];
        for (int i = 0; i < c.length; i++) {
            a[i] = Integer.parseInt(String.valueOf(c[i]));
        }
        return a;
    }

}

