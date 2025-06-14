package org.justing.commons.util;

import junit.framework.TestCase;

public class IdCardValidatorUtilTest extends TestCase {

    public void testGetPowerSum() {
    }

    public void testGetCheckCodeBySum() {
        for (int i = 0; i < 100000; i++) {
            String checkCodeBySum = IdCardValidatorUtil.getCheckCodeBySum(i);
            if (null == checkCodeBySum) {
                System.out.println("ops");
                break;
            }
        }
    }
}