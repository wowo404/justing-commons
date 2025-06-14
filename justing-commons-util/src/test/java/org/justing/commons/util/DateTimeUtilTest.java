package org.justing.commons.util;

import junit.framework.TestCase;

import java.util.Date;

public class DateTimeUtilTest extends TestCase {

    public void testGetFirstDayOfMonth() {
        System.out.println(DateTimeUtil.getFirstDayOfMonth(new Date()));
    }

    public void testGetLastDayOfMonth() {
        System.out.println(DateTimeUtil.getLastDayOfMonth(new Date()));
    }

    public void testGetBeginningOfDay() {
        System.out.println(DateTimeUtil.getBeginningOfDay(new Date()));
    }

    public void testGetEndOfDay() {
        System.out.println(DateTimeUtil.getEndOfDay(new Date()));
    }

    public void testAddMilliseconds() {
        long ms = Integer.MIN_VALUE * 3L - 20;
        Date date = DateTimeUtil.addMilliseconds(new Date(), ms);
        System.out.println(date);
    }
}