package org.justing.commons.util.http;

import org.apache.http.HttpEntity;
import org.apache.http.HttpStatus;
import org.apache.http.NameValuePair;
import org.apache.http.StatusLine;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.ssl.TrustStrategy;
import org.apache.http.util.EntityUtils;
import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.*;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * httpClient工具，https情况下接受未信任的证书
 */
public class HttpClientUtil {

    private static String DEFAULT_CHARSET = "UTF-8";
    private static String DEFAULT_CER_FILE_NAME = "https.cer";
    private static CloseableHttpClient httpClient;

    /**
     * 如果要是使用不同的charset或https文件名，则调用发送请求前先调用此方法
     * @param charset 编码
     * @param cerFileName https文件
     */
    public static void init(String charset, String cerFileName) {
        DEFAULT_CHARSET = charset;
        DEFAULT_CER_FILE_NAME = cerFileName;
        try {
            httpClient = acceptsUntrustedCertsHttpClient();
        } catch (Exception e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

    /**
     * restful的get方式发送请求
     *
     * @param url
     * @param headers   请求头
     * @param urlParams 要附在url上的value参数
     * @return
     */
    public String getByRestful(String url, Map<String, String> headers, List<Object> urlParams) {
        //http://www.abc.com/a.html/1/2/3
        if (null != urlParams) {
            StringBuilder sb = new StringBuilder();
            for (Object param : urlParams) {
                sb.append("/").append(encode(param));
            }
            if (url.endsWith("/")) {
                url = url.substring(0, url.length() - 1);
            }
            url += sb.toString();
        }
        return get(url, headers);
    }

    /**
     * 标准的get方式发送请求
     *
     * @param url
     * @param headers   请求头
     * @param urlParams 要附在url上的key和value参数
     * @return
     */
    public static String getByStandard(String url, Map<String, String> headers, Map<String, Object> urlParams) {
        //http://www.abc.com/a.html?a=1&b=1
        if (null != urlParams) {
            if (!url.contains("?")) {
                url += "?";
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Object> entry : urlParams.entrySet()) {
                sb.append("&").append(entry.getKey()).append(encode(entry.getValue()));
            }
            if (url.endsWith("&")) {
                url = url.substring(0, url.length() - 1);
            }
            url += sb.toString();
        }
        return get(url, headers);
    }

    /**
     * json方式发送请求，返回json
     *
     * @param url
     * @param headers 请求头
     * @param json    request body，json格式字符串
     * @return
     */
    public static String postJSON(String url, Map<String, String> headers, String json) {
        HttpEntity httpEntity = new StringEntity(json, DEFAULT_CHARSET);
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json, */*");
        return post(url, httpEntity, headers);
    }

    /**
     * 表单形式发送请求，返回json
     *
     * @param url
     * @param headers 请求头
     * @param params  form表单内容
     * @return
     */
    public static String postForm(String url, Map<String, String> headers, Map<String, Object> params) {
        List<NameValuePair> formParams = new ArrayList<>();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            formParams.add(new BasicNameValuePair(entry.getKey(), String.valueOf(entry.getValue())));
        }
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", "application/x-www-form-urlencoded");
        headers.put("Accept", "application/json, */*");
        HttpEntity formEntity = new UrlEncodedFormEntity(formParams, Charset.forName(DEFAULT_CHARSET));
        return post(url, formEntity, headers);
    }

    /**
     * xml方式发送请求，返回字符串（未知格式）
     *
     * @param url
     * @param headers 请求头
     * @param params  request body，xml格式字符串
     * @return
     */
    public static String postXML(String url, Map<String, String> headers, String params) {
        HttpEntity httpEntity = new StringEntity(params, DEFAULT_CHARSET);
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", "application/x-fox");
        headers.put("connection", "close");
        headers.put("user-agent", "gSOAP/2.7");
        headers.put("dont_redispatch", "1");
        return post(url, httpEntity, headers);
    }

    private static String get(String url, Map<String, String> headers) {
        HttpGet httpGet = new HttpGet(url);
        if (null != headers) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpGet.addHeader(entry.getKey(), entry.getValue());
            }
        }
        CloseableHttpResponse response = execute(url, httpGet);
        return transfer(response);
    }

    private static String post(String url, HttpEntity httpEntity, Map<String, String> headers) {
        HttpPost httpPost = new HttpPost(url);
        if (null != headers) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpPost.addHeader(entry.getKey(), entry.getValue());
            }
        }
        httpPost.setEntity(httpEntity);
        CloseableHttpResponse response = execute(url, httpPost);
        return transfer(response);
    }

    /**
     * 响应码非200，直接抛出异常
     */
    private static String transfer(CloseableHttpResponse response) {
        StatusLine statusLine = response.getStatusLine();
        if (statusLine.getStatusCode() == HttpStatus.SC_OK) {
            try {
                return EntityUtils.toString(response.getEntity(), Charset.forName(DEFAULT_CHARSET));
            } catch (Exception e) {
                e.printStackTrace();
                throw new CommonException(e);
            }
        } else {
            String code = String.valueOf(statusLine.getStatusCode());
            String reason = statusLine.getReasonPhrase();
            throw new CommonException(CommonCodeEnum.SEND_REQUEST_RESPONSE_FAILURE, code, reason);
        }
    }

    private static CloseableHttpResponse execute(String url, HttpRequestBase httpRequestBase) {
        try {
            if (null == httpClient) {
                httpClient = acceptsUntrustedCertsHttpClient();
            }
            httpRequestBase.setConfig(createRequestConfig());
            return httpClient.execute(httpRequestBase);
        } catch (Exception e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

    /**
     * 文件上传
     *
     * @param url
     * @param filePath 待上传的文件路径
     * @param params   form表单的其他参数
     * @param headers  请求头
     * @param charset  编码，如果为null，则使用utf-8
     * @return
     */
    public static String uploadFile(String url, String filePath, Map<String, String> params, Map<String, String> headers, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        //builder会自动创建Content-Type:multipart/form-data
        MultipartEntityBuilder builder = MultipartEntityBuilder.create();
        builder.addBinaryBody("file", new File(filePath));
        for (Map.Entry<String, String> entry : params.entrySet()) {
            builder.addTextBody(entry.getKey(), entry.getValue());
        }
        HttpEntity fileEntity = builder.build();
        return post(url, fileEntity, headers);
    }

    /**
     * 文件下载
     *
     * @param url
     * @param path    文件保存路径
     * @param headers 请求头
     * @return
     */
    public static boolean downloadFile(String url, String path, Map<String, String> headers) {
        FileOutputStream fos = null;
        BufferedOutputStream bos = null;
        try {
            HttpGet httpGet = new HttpGet(url);
            if (null != headers) {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    httpGet.addHeader(entry.getKey(), entry.getValue());
                }
            }
            CloseableHttpResponse response = execute(url, httpGet);
            StatusLine statusLine = response.getStatusLine();
            if (null != statusLine && statusLine.getStatusCode() == HttpStatus.SC_OK) {
                fos = new FileOutputStream(path);
                bos = new BufferedOutputStream(fos);
                response.getEntity().writeTo(bos);
                return true;
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new CommonException(e);
        } finally {
            try {
                if (null != bos) {
                    bos.close();
                }
                if (null != fos) {
                    fos.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
                //do nothing
            }
        }
        return false;
    }

    /**
     * 创建忽略untrusted https的httpClient，使用PoolingHttpClientConnectionManager
     * 如果有证书，则必须把证书放在classpath下，并且名称为https.cer
     */
    private static CloseableHttpClient acceptsUntrustedCertsHttpClient()
            throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException, IOException, CertificateException, NoSuchProviderException {
        HttpClientBuilder b = HttpClientBuilder.create();

        InputStream is = HttpClientUtil.class.getClassLoader().getResourceAsStream(DEFAULT_CER_FILE_NAME);
        KeyStore keyStore = null;
        if (null != is) {
            keyStore = KeyStore.getInstance("JKS");
            //keyStore的默认密码就是changeit
            keyStore.load(is, "changeit".toCharArray());
        }
        // setup a Trust Strategy that allows all certificates.
        SSLContext sslContext = new SSLContextBuilder().loadTrustMaterial(keyStore, new TrustStrategy() {
            public boolean isTrusted(X509Certificate[] arg0, String arg1) throws CertificateException {
                return true;
            }
        }).build();
        b.setSSLContext(sslContext);

        // don't check Hostnames, either.
        // -- use SSLConnectionSocketFactory.getDefaultHostnameVerifier(), if
        // you don't want to weaken
        HostnameVerifier hostnameVerifier = NoopHostnameVerifier.INSTANCE;

        // here's the special part:
        // -- need to create an SSL Socket Factory, to use our weakened "trust strategy";
        // -- and create a Registry, to register it.
        SSLConnectionSocketFactory sslSocketFactory = new SSLConnectionSocketFactory(sslContext, hostnameVerifier);
        Registry<ConnectionSocketFactory> socketFactoryRegistry = RegistryBuilder.<ConnectionSocketFactory>create()
                .register("http", PlainConnectionSocketFactory.getSocketFactory())
                .register("https", sslSocketFactory)
                .build();

        // now, we create connection-manager using our Registry.
        // -- allows multi-threaded use
        PoolingHttpClientConnectionManager connMgr = new PoolingHttpClientConnectionManager(socketFactoryRegistry);
        connMgr.setMaxTotal(200);//整个连接池的最大连接数，默认是20
        connMgr.setDefaultMaxPerRoute(20);//每个route的默认连接数，默认是2
        //validateAfterInactivity 空闲永久连接检查间隔，这个牵扯的还比较多
        //官方推荐使用这个来检查永久链接的可用性，而不推荐每次请求的时候才去检查
        connMgr.setValidateAfterInactivity(2000);
        b.setConnectionManager(connMgr);

        // finally, build the HttpClient;
        // -- done!
        CloseableHttpClient client = b.setDefaultRequestConfig(createRequestConfig()).build();

        return client;
    }

    private static RequestConfig createRequestConfig() {
        return RequestConfig.custom().setSocketTimeout(10000).setConnectTimeout(5000).setConnectionRequestTimeout(5000).build();
    }

    private static String encode(Object obj) {
        try {
            return URLEncoder.encode(String.valueOf(obj), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

}
