package org.justing.commons.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 序列号生成器
 *
 * @author liuzhangsheng
 * @create 2019/3/28
 */
public class SerialNumberGenerator {
    private static AtomicInteger number = new AtomicInteger(0);

    private SerialNumberGenerator() {
    }

    public static synchronized String getNextNumber() {
        number.incrementAndGet();
        if (number.get() > 999999) {
            number.set(1);
        }

        String numStr = String.valueOf(number.get());
        StringBuilder sb = new StringBuilder(numStr);
        for (int i = 0; i < 6 - numStr.length(); i++) {
            sb.insert(0, "0");
        }
        return sb.toString();
    }

    public static synchronized String getNextNumberWithDate() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        return now.format(dateTimeFormatter) + getNextNumber();
    }

}
