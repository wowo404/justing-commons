package org.justing.commons.util.http;

import org.junit.Test;

import static org.junit.Assert.*;

public class JDKHttpUtilTest {

    @Test
    public void get() {
        String url = "https://www.baidu.com";
        String resp = JDKHttpUtil.get(url, null, null);
        System.out.println(resp);
    }

    @Test
    public void postForm() {
    }

    @Test
    public void postJson() {
    }
}