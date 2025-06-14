package org.justing.commons.util;

import org.junit.Test;

import java.util.Date;

public class DateFormatUtilTest {

    @Test
    public void formatFour() {
        String dateStr = Long.toString(System.currentTimeMillis() / 1000L);
        System.out.println(dateStr);
        System.out.println(new Date().getTime());
        System.out.println(new Date(1610899200 * 1000L));
        String formatFour = DateFormatUtil.formatFour(new Date(1610899200));
        System.out.println(formatFour);
    }

    @Test
    public void testParse() {
        Date yyMMdd = DateFormatUtil.parse("19241332", "yyyyMMdd");
        System.out.println(yyMMdd);
    }
}