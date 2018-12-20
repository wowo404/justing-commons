package org.justing.commons.util;

import org.justing.commons.exception.GenericException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * 日期时间计算相关的类
 */
public final class DateTimeUtil {

    private static final int DEFAULT_SECOND = 59;

    private static final int DEFAULT_MINUTE = 59;

    private static final int DEFALUT_HOUR_OF_DAY = 23;

    /**
     * 一天（毫秒）
     */
    public static final long ONE_DAY_MILSEC = 24 * 60 * 60 * 1000;

    public static final long FIRST_DAY_OFFSET_MILSEC = 8 * 60 * 60 * 1000;

    public static final long ONE_DAY_SEC = 24 * 60 * 60;

    public static final long ONE_HOUR_MIL_SEC = 60 * 60 * 1000;

    public static final long ONE_SECOND_MIL_SEC = 1000;

    private static final String BLANK = " ";
    private static final String DATE_FORMAT_STRING = "yyyy-MM-dd HH:mm:ss";
    private static final int ONE_YEAR_MONTH_TOTAL = 12;
    private static final int ONE_MONTH_MAX_DAY = 31;

    /**
     * 获取当前年份
     *
     * @return
     */
    public static int getYear() {
        return Calendar.getInstance().get(Calendar.YEAR);
    }

    /**
     * 计算2个日期相差多少小时 (d1-d2)
     *
     * @param d1
     * @param d2
     * @return
     */
    public static double dateTimeDiff(Date d1, Date d2) {
        return (double) dateMilliSecondDiff(d1, d2) / (double) ONE_HOUR_MIL_SEC;
    }

    /**
     * 死算2个日期相差多少天(d1-d2)
     *
     * @param d1
     * @param d2
     * @return
     */
    public static double dayTimeDiff(Date d1, Date d2) {
        return (double) dateMilliSecondDiff(d1, d2) / (double) ONE_DAY_MILSEC;
    }

    /**
     * 计算2个日期相差多少秒(d1-d2)
     *
     * @param d1 开始日期
     * @param d2 结束日期
     * @return
     */
    public static double secondTimeDiff(Date d1, Date d2) {
        assertDateParamsRequired(d1, d2);
        return (double) dateMilliSecondDiff(d1, d2) / (double) ONE_SECOND_MIL_SEC;
    }

    /**
     * 判断两个日期是否相差几年
     *
     * @param d1    开始日期
     * @param d2    结束日期
     * @param years 年数
     * @return true 表示相差小于年数 ，false 表示相差大于年数,精确度为天
     */
    public static boolean isDateTimeDiff(Date d1, Date d2, int years) {
        assertDateParamsRequired(d1, d2);
        Calendar testTimeCalendar = Calendar.getInstance();
        testTimeCalendar.setTime(d1);
        testTimeCalendar.add(Calendar.YEAR, years);
        return DateTimeUtil.dayTimeDiff(d2, testTimeCalendar.getTime()) < 1;
    }

    /**
     * 计算的两时间相差的年数
     *
     * @param d1
     * @param d2
     * @return
     */
    public static int yearTimeDiff(Date d1, Date d2) {
        assertDateParamsRequired(d1, d2);
        Calendar c1 = Calendar.getInstance();
        c1.setTime(d1);
        Calendar c2 = Calendar.getInstance();
        c2.setTime(d2);
        return c1.get(Calendar.YEAR) - c2.get(Calendar.YEAR);
    }

    public static Long dateIntervalContainStartDay(Date d1, Date d2) {
        return dateDayDiff(d1, d2) + 1;
    }

    /**
     * 计算2个日期相差多少 天 (d1-d2)
     *
     * @param d1
     * @param d2
     * @return
     */
    public static Long dateDayDiff(Date d1, Date d2) {
        long millis1 = d1.getTime() + FIRST_DAY_OFFSET_MILSEC;
        long millis2 = d2.getTime() + FIRST_DAY_OFFSET_MILSEC;
        long day1 = millis1 / ONE_DAY_MILSEC;
        long day2 = millis2 / ONE_DAY_MILSEC;
        return day1 - day2;
    }

    /**
     * 计算2个日期相差毫秒数 (d1-d2)
     *
     * @param d1
     * @param d2
     * @return
     */
    public static long dateMilliSecondDiff(Date d1, Date d2) {
        long millis1 = d1.getTime();
        long millis2 = d2.getTime();
        return millis1 - millis2;
    }

    /**
     * 以"天"为单位计算两个日期间的间隔(endDate - beginDate)<br>
     * <br>
     * 例如：<br>
     * 2010-10-10 14:04:00 与 2010-10-10 23:59:59的间隔为 0 <br>
     * 2010-10-10 23:59:59 与 2010-10-11 00:00:00的间隔为 1 <br>
     * 2010-10-11 00:00:00 与 2010-10-10 23:59:59的间隔为 -1 <br>
     *
     * @param beginDate
     * @param endDate
     * @return 天数, 如果beginDate或者endDate为Null则会抛出运行时异常
     * @author michael.yangf
     */
    public static long countLoanTerm(Date beginDate, Date endDate) {
        return DateTimeUtil.dateDayDiff(endDate, beginDate);
    }

    /**
     * 获取标准的时间,格式为"yyyy-mm-dd"，去除param中的时分秒和毫秒信息<br>
     * 如果输入参数为null,则返回null<br>
     * <br>
     * 输入参数不会被修改,返回的是新的对象
     *
     * @param param
     * @return
     * @author michael.yangf
     */
    public static Date getStandardDate(Date param) {
        if (null == param) {
            return null;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(param);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        return calendar.getTime();
    }

    /**
     * 按分钟偏移,计算source指定日期的minutes分钟后的日期
     */
    public static Date addMinutes(Date srcDate, int minutes) {
        return addDate(srcDate, Calendar.MINUTE, minutes);
    }

    /**
     * 按日偏移,计算source指定日期的days天后的日期<Br>
     *
     * @param source, 要求非空
     * @param days,   天数,可以为负
     * @return 新创建的Date对象
     * @author michael.yangf
     */
    public static Date addDays(Date source, int days) {
        return addDate(source, Calendar.DAY_OF_MONTH, days);
    }

    /**
     * 按月偏移,计算source指定日期的months月后的日期<Br>
     *
     * @param source, 要求非空
     * @param months, 月数,可以为负
     * @return 新创建的Date对象
     * @author michael.yangf
     * @since 1.3.0
     */
    public static Date addMonths(Date source, int months) {
        return addDate(source, Calendar.MONTH, months);
    }

    /**
     * 按年偏移,计算source指定日期的years年后的日期<Br>
     *
     * @param source, 要求非空
     * @param years,  年数,可以为负
     * @return 新创建的Date对象
     * @author michael.yangf
     * @since 1.3.0
     */
    public static Date addYears(Date source, int years) {
        return addDate(source, Calendar.YEAR, years);
    }

    /**
     * 计算两个日期的间隔月份
     *
     * @param beginDate
     * @param endDate
     * @return endDate - beginDate的间隔月份
     */
    public static int calMonthDiff(Date beginDate, Date endDate) {

        Calendar beginCal = Calendar.getInstance();
        beginCal.setTime(beginDate);

        Calendar endCal = Calendar.getInstance();
        endCal.setTime(endDate);

        int yearDiff = endCal.get(Calendar.YEAR) - beginCal.get(Calendar.YEAR);
        int monthDiff = ONE_YEAR_MONTH_TOTAL * yearDiff + endCal.get(Calendar.MONTH) - beginCal.get(Calendar.MONTH);

        return monthDiff;
    }

    /**
     * 计算两个日期的间隔月份
     *
     * @param beginDate
     * @param endDate
     * @return endDate - beginDate的间隔月份
     */
    public static int monthDiff(Date beginDate, Date endDate) {
        if (beginDate == null || endDate == null) {
            return 0;
        }
        Calendar beginCal = Calendar.getInstance();
        beginCal.setTime(beginDate);

        Calendar endCal = Calendar.getInstance();
        endCal.setTime(endDate);

        int yearDiff = endCal.get(Calendar.YEAR) - beginCal.get(Calendar.YEAR);
        int monthDiff = ONE_YEAR_MONTH_TOTAL * yearDiff + endCal.get(Calendar.MONTH) - beginCal.get(Calendar.MONTH);

        return monthDiff;
    }

    /**
     * 判断当前日期是否为该月的最后一天
     *
     * @param date
     * @return
     */
    public static boolean isLastDayOfMonth(Date date) {
        Calendar cald = Calendar.getInstance();
        cald.setTime(date);
        int today = cald.get(Calendar.DAY_OF_MONTH);
        int lastDayOfMonth = cald.getMaximum(Calendar.DAY_OF_MONTH);
        return today == lastDayOfMonth;
    }

    /**
     * 判断当前日期是否为该月的第一天
     *
     * @param date
     * @return
     */
    public static boolean isFirstDayOfMonth(Date date) {
        Calendar cald = Calendar.getInstance();
        cald.setTime(date);
        int today = cald.get(Calendar.DAY_OF_MONTH);
        return today == 1;
    }

    /**
     * 只比较时间而忽略日期。 如2010-01-01 12:00:00 与 2010-01-02
     * 11:00:00比较返回true，因为12点比11点晚。
     *
     * @param curDate
     * @param baseDate
     * @return
     */
    public static boolean laterThanBaseIgnoreDate(Date curDate, Date baseDate) {
        long millis1 = curDate.getTime() + FIRST_DAY_OFFSET_MILSEC;
        long millis2 = baseDate.getTime() + FIRST_DAY_OFFSET_MILSEC;
        long curTime = millis1 % ONE_DAY_MILSEC;
        long baseTime = millis2 % ONE_DAY_MILSEC;

        return curTime > baseTime;
    }

    /**
     * 根据参数指定的年月日信息生成Date对象，其时分秒、毫秒均为0<br>
     * 注意，和Calendar类型的月份数不一样，本方法的month参数的有效范围是1-12<br>
     *
     * @param year
     * @param month
     * @param date
     * @return 如果month参数不合法，返回null
     */
    public static Date getDate(int year, int month, int date) {

        if (month < 1 || month > ONE_YEAR_MONTH_TOTAL) {
            return null;
        }

        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month - 1, date, 0, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        return calendar.getTime();
    }

    /**
     * 获取指定日期的DAY_OF_MONTH信息<br>
     *
     * @param date
     * @return 日期的DAY_OF_MONTH信息
     * @author michael.yangf
     * @since 2.0.0
     */
    public static short getDayOfMonth(Date date) {
        assertDateParamsRequired(date);

        Calendar c = Calendar.getInstance();
        c.setTime(date);

        return (short) c.get(Calendar.DAY_OF_MONTH);
    }

    /**
     * 接受一个日期，然后返回这个日期所属的日历年的最后一天。 举例来说，如果传入"2012-06-01", 那么返回结果是"2012-12-31"
     *
     * @param date
     * @return
     * @author xiaobing.songxb
     */

    public static Date getLastDayOfYear(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date == null ? new Date() : date);
        calendar.set(Calendar.MONTH, ONE_YEAR_MONTH_TOTAL - 1); // calendar's month is 0-based, so we minus it by 1
        calendar.set(Calendar.DATE, ONE_MONTH_MAX_DAY);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * 获取当前时间的月份中大天数
     *
     * @param currentDate
     * @return
     */
    public static int getMaxDayNum(Date currentDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentDate);
        return calendar.getActualMaximum(Calendar.DAY_OF_MONTH);

    }

    /**
     * 接受一个日期，然后返回这个日期所属的日历月的最后一天。 举例来说，如果传入"2012-06-01", 那么返回结果是"2012-06-31"
     *
     * @param date
     * @return
     * @author xiaobing.songxb
     */
    public static Date getLastDayOfMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        Date tempDate = (date == null ? new Date() : date);
        calendar.setTime(tempDate);
        calendar.set(Calendar.DATE, getMaxDayNum(tempDate));
        calendar.set(Calendar.HOUR_OF_DAY, DEFALUT_HOUR_OF_DAY);
        calendar.set(Calendar.MINUTE, DEFAULT_MINUTE);
        calendar.set(Calendar.SECOND, DEFAULT_SECOND);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * 接受一个日期，然后返回这个日期所属的日历月的第一天。 举例来说，如果传入"2012-06-15", 那么返回结果是"2012-06-01"
     *
     * @param date
     * @return
     * @author xiaobing.songxb
     */
    public static Date getFirstDayOfMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date == null ? new Date() : date);
        calendar.set(Calendar.DATE, 1);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    public static Date getLastMonthOfCurrentMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date == null ? new Date() : date);
        calendar.set(Calendar.MONTH, calendar.get(Calendar.MONTH) - 1);
        return calendar.getTime();
    }


    // Add Date并且返回一个新的日历对象
    private static Date addDate(Date date, int calendarField, int amount) {
        assertDateParamsRequired(date);

        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(calendarField, amount);
        return c.getTime();
    }

    /**
     * 获取当月的天数
     *
     * @return 天数
     */
    public static int getDaysInCurrentMonth() {
        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.MONTH, cal.get(Calendar.MONTH) + 1);
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.DATE, cal.get(Calendar.DATE) - 1);
        return cal.get(Calendar.DAY_OF_MONTH);
    }

    /**
     * 用指定的时分秒替换指定日期的时分秒
     *
     * @param date 指定的日期
     * @param time 时分秒,格式[HH:mm:ss],例如23:59:59,09:01:01
     * @return 替换后的日期，如果转化日期异常，返回转化前的日期
     */
    public static Date appendDateAndTime(Date date, String time) {
        try {

            String dateString = new SimpleDateFormat("yyyy-MM-dd").format(date);
            dateString = dateString.concat(BLANK).concat(time);
            return new SimpleDateFormat(DATE_FORMAT_STRING).parse(dateString);
        } catch (ParseException e) {
            throw new GenericException(e);
        }
    }

    private static void assertDateParamsRequired(Date... dates) {
        for (Date date : dates) {
            if (date == null) {
                throw new IllegalArgumentException("The Date type parameters are required.");
            }
        }
    }

    /**
     * 根据date获取range个月后的同一天，如果当天不存在，则获取这个月的最后一天
     */
    public static Date getSameDayInAppointMonth(Date date, Integer range) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.MONTH, range);
        return c.getTime();
    }

}
