package org.justing.commons.util.http;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class HttpClientUtilTest {

    @Test
    public void getByRestful() {
        String url = "https://blog.csdn.net/qianyan0365/article/details";
        List<Object> urlParams = new ArrayList<>();
        urlParams.add(78641989);
        String resp = HttpClientUtil.getByRestful(url, null, urlParams);
        System.out.println(resp);
    }

    @Test
    public void getByStandard() {
        String url = "https://blog.csdn.net/qianyan0365/article/details";
        Map<String, Object> map = new HashMap<>();
        String resp = HttpClientUtil.getByStandard(url, null, map);
        System.out.println(resp);
    }

    @Test
    public void postJSON() {
    }

    @Test
    public void postForm() {
    }

    @Test
    public void postXML() {
    }

    @Test
    public void uploadFile() {
    }

    @Test
    public void downloadFile() {
    }
}