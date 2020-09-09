package org.justing.commons.util;

import org.justing.commons.exception.CommonException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 日期时间格式化相关的类
 * format
 * parse
 */
public final class DateFormatUtil {

    private final static String PATTERN_ONE = "yyyyMM";
    private final static String PATTERN_TWO = "yyyyMMdd";
    private final static String PATTERN_THREE = "yyyy-MM-dd";
    private final static String PATTERN_FOUR = "yyyy-MM-dd HH:mm:ss";
    private final static String PATTERN_FIVE = "yyyyMMddHHmmss";
    private final static String PATTERN_SIX = "yyyy-MM-dd HH:mm:ss.SSS";
    private final static String PATTERN_SEVEN = "HH:mm:ss";
    private final static String PATTERN_EIGHT = "yyyy/MM/dd";

    public static Date parse(String date, String pattern) {
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        try {
            return sdf.parse(date);
        } catch (ParseException e) {
            throw new CommonException(e);
        }
    }

    public static Date parseOne(String date) {
        return parse(date, PATTERN_ONE);
    }

    public static Date parseTwo(String date) {
        return parse(date, PATTERN_TWO);
    }

    public static Date parseThree(String date) {
        return parse(date, PATTERN_THREE);
    }

    public static Date parseFour(String date) {
        return parse(date, PATTERN_FOUR);
    }

    public static Date parseFive(String date) {
        return parse(date, PATTERN_FIVE);
    }

    public static Date parseSix(String date) {
        return parse(date, PATTERN_SIX);
    }

    public static Date parseSeven(String date) {
        return parse(date, PATTERN_SEVEN);
    }

    public static Date parseEight(String date) {
        return parse(date, PATTERN_EIGHT);
    }

    public static String format(Date date, String pattern) {
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(date);
    }

    public static String formatOne(Date date) {
        return format(date, PATTERN_ONE);
    }

    public static String formatTwo(Date date) {
        return format(date, PATTERN_TWO);
    }

    public static String formatThree(Date date) {
        return format(date, PATTERN_THREE);
    }

    public static String formatFour(Date date) {
        return format(date, PATTERN_FOUR);
    }

    public static String formatFive(Date date) {
        return format(date, PATTERN_FIVE);
    }

    public static String formatSix(Date date) {
        return format(date, PATTERN_SIX);
    }

    public static String formatSeven(Date date) {
        return format(date, PATTERN_SEVEN);
    }

    public static String formatEight(Date date) {
        return format(date, PATTERN_EIGHT);
    }

    public static String joinIntToStringDate(int year, int month, int day, int hour, int minute, int second) {
        StringBuilder sb = new StringBuilder();
        sb.append(year);
        sb.append(month < 10 ? "0" + month : month);
        sb.append(day < 10 ? "0" + day : day);
        sb.append(hour < 10 ? "0" + hour : hour);
        sb.append(minute < 10 ? "0" + minute : minute);
        sb.append(second < 10 ? "0" + second : second);
        return sb.toString();
    }

}
