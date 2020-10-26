package org.justing.commons.util.http;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HttpClientUtilTest {

    @Test
    public void getByRestful() {
        String url = "https://blog.csdn.net/qianyan0365/article/details";
        List<Object> urlParams = new ArrayList<>();
        urlParams.add(78641989);
        String resp = HttpClientUtil.getByRestful(url, null, urlParams, null);
        System.out.println(resp);
    }

    @Test
    public void getByStandard() {
//        String url = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=wx2af68394cd63224f&secret=1bb298bdc50099129670d858c169ca64";
        String url = "https://api.weixin.qq.com/cgi-bin/ticket/getticket?access_token=22_z4zDDz0uoX5SMyQXE1aIX0GPYjOhUQcf0o1evNhW-QkJDYBYkMuHD6mFIPbhap7_RhdJwJR5lpA4S2-gJSDsOcBQDCbHibHEZ0e8ETXXV-8lFUvwa3uVFSsMiOwuOTb7awtHIJ_pgScT2385DCJjAGAZYF&type=jsapi";
        Map<String, Object> map = new HashMap<>();
//        map.put("wd", "ip");
        String resp = HttpClientUtil.getByStandard(url, null, map, null);
        System.out.println(resp);
    }

    @Test
    public void postJSON() {
        String url = "http://39.105.165.90:10052/account/login";
        String json = "{\"mobile\":\"13512345678\",\"password\":\"123456\"}";
        String result = HttpClientUtil.postJSON(url, null, json, null);
        System.out.println(result);
    }

    @Test
    public void postForm() {
        //请求这个url得到的响应，content-type是application/json; charset=iso-8859-1，但实际却要用utf-8
        String url = "https://api.ifcert.org.cn/p2p/status/test";
        Map<String, String> headers = new HashMap<>();
        Map<String, Object> params = new HashMap<>();
        params.put("apiKey", "67d5c75bc6cfb8f467ee13ceebba0d618d3ab1a2b6497ca7e7a3bea29276e64c");
        params.put("msg", "{\"version\":\"1.5\",\"batchNum\":\"CERT20190409005_20190531_1559268505708\",\"checkCode\":\"5763fcd1ff1838dd0af76e57def85180\",\"totalNum\":\"1\",\"sentTime\":\"2019-05-31 10:08:25\",\"sourceCode\":\"CERT20190409005\",\"infType\":\"6\",\"dataType\":\"1\",\"timestamp\":\"1559268505508\",\"nonce\":\"1c3538bc\",\"dataList\":[{\"version\":\"1.5\",\"sourceCode\":\"CERT20190409005\",\"sourceProductCode\":\"Pro1222323\",\"productStatus\":\"2\",\"productDate\":\"2016-05-12 18:33:59\"}]}");
        HttpClientUtil.init("cacerts");
        String result = HttpClientUtil.postForm(url, headers, params, null);
        System.out.println(result);
    }

    @Test
    public void postXML() {
    }

    @Test
    public void uploadFile() {
        String loginUrl = "http://127.0.0.1:9011/admin/user/login";
        String uploadUrl = "http://127.0.0.1:9011/admin/file/upload";
        Map<String, String> headers = new HashMap<>();
        String json = "{\"account\":\"admin\",\"password\":\"lghf888888\"}";
        String resp = HttpClientUtil.postJSON(loginUrl, headers, json, null);
        System.out.println(resp);
        if (!resp.contains("0")){
            return;
        }
        String filePath = "/Users/liuzhangsheng/Desktop/test.png";
        Map<String, String> params = new HashMap<>();
        String fileUploadResp = HttpClientUtil.uploadFile(uploadUrl, filePath, headers, params, null);
        System.out.println(fileUploadResp);
    }

    @Test
    public void downloadFile() {
    }
}