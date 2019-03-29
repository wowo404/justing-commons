package org.justing.commons.util;

import org.junit.Assert;
import org.junit.Test;

public class SerialNumberGeneratorTest {

    @Test
    public void getNextNumber() {
        String nextNumber = SerialNumberGenerator.getNextNumber();
        System.out.println(nextNumber);
        Assert.assertNotNull(nextNumber);
    }

    @Test
    public void getNextNumberWithDate(){
        String nextNumberWithDate = SerialNumberGenerator.getNextNumberWithDate();
        System.out.println(nextNumberWithDate);
    }

}
