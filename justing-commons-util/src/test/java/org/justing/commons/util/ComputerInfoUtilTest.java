package org.justing.commons.util;

import org.junit.Test;

public class ComputerInfoUtilTest {

    @Test
    public void getComputerInfo() {
        ComputerInfoUtil.ComputerInfo computerInfo = ComputerInfoUtil.getComputerInfo();
        System.out.println(computerInfo.getWebIp());
    }
}
