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
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.ssl.SSLContextBuilder;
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
import java.util.*;

/**
 * httpClient工具，https情况下接受未信任的证书
 */
public class HttpClientUtil {

    private static String DEFAULT_CHARSET = "UTF-8";
    private static Set<String> DEFAULT_CER_FILE_NAME_ARRAY = new HashSet<>();
    private static CloseableHttpClient httpClient;

    /**
     * 如果要是使用不同的https文件名，则调用发送请求前先调用此方法，调用一次即可，建议放在调用方系统启动时做
     *
     * @param cerFileName https文件，必须放在classpath下
     */
    public static void init(String cerFileName) {
        if (null != cerFileName && !"".equals(cerFileName)) {
            DEFAULT_CER_FILE_NAME_ARRAY.add(cerFileName);
        }
    }

    /**
     * restful的get方式发送请求
     *
     * @param url
     * @return
     */
    public static String getByRestful(String url) {
        return getByRestful(url, null, null, null);
    }

    /**
     * restful的get方式发送请求
     *
     * @param url
     * @param urlParams
     * @return
     */
    public static String getByRestful(String url, List<Object> urlParams) {
        return getByRestful(url, null, urlParams, null);
    }

    /**
     * restful的get方式发送请求
     *
     * @param url
     * @param headers   请求头
     * @param urlParams 要附在url上的value参数
     * @return
     */
    public static String getByRestful(String url, Map<String, String> headers, List<Object> urlParams, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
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
        return get(url, headers, charset);
    }

    public static InputStream getByRestfulReturnStream(String url, List<Object> urlParams) {
        return getByRestfulReturnStream(url, null, urlParams);
    }

    /**
     * restful的get方式发送请求
     *
     * @param url
     * @param headers   请求头
     * @param urlParams 要附在url上的value参数
     * @return
     */
    public static InputStream getByRestfulReturnStream(String url, Map<String, String> headers, List<Object> urlParams) {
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
     * @return
     */
    public static String getByStandard(String url) {
        return getByStandard(url, null, null, null);
    }

    /**
     * 标准的get方式发送请求
     *
     * @param url
     * @param urlParams
     * @return
     */
    public static String getByStandard(String url, Map<String, Object> urlParams) {
        return getByStandard(url, null, urlParams, null);
    }

    /**
     * 标准的get方式发送请求
     *
     * @param url
     * @param headers   请求头
     * @param urlParams 要附在url上的key和value参数
     * @return
     */
    public static String getByStandard(String url, Map<String, String> headers, Map<String, Object> urlParams, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        //http://www.abc.com/a.html?a=1&b=1
        if (null != urlParams) {
            if (!url.contains("?")) {
                url += "?";
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Object> entry : urlParams.entrySet()) {
                sb.append("&").append(entry.getKey()).append("=").append(encode(entry.getValue()));
            }
            if (url.endsWith("&")) {
                url += sb.substring(1, sb.length());
            } else {
                if (url.contains("=")) {
                    url += sb.toString();
                } else {
                    url += sb.substring(1, sb.length());
                }
            }
        }
        return get(url, headers, charset);
    }

    public static InputStream getByStandardReturnStream(String url) {
        return getByStandardReturnStream(url, null, null);
    }

    public static InputStream getByStandardReturnStream(String url, Map<String, String> headers) {
        return getByStandardReturnStream(url, headers, null);
    }

    /**
     * 标准的get方式发送请求
     *
     * @param url
     * @param headers   请求头
     * @param urlParams 要附在url上的key和value参数
     * @return
     */
    public static InputStream getByStandardReturnStream(String url, Map<String, String> headers, Map<String, Object> urlParams) {
        //http://www.abc.com/a.html?a=1&b=1
        if (null != urlParams) {
            if (!url.contains("?")) {
                url += "?";
            }
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Object> entry : urlParams.entrySet()) {
                sb.append("&").append(entry.getKey()).append("=").append(encode(entry.getValue()));
            }
            if (url.endsWith("&")) {
                url += sb.substring(1, sb.length());
            } else {
                if (url.contains("=")) {
                    url += sb.toString();
                } else {
                    url += sb.substring(1, sb.length());
                }
            }
        }
        return get(url, headers);
    }

    /**
     * json方式发送请求，返回字符串
     *
     * @param url
     * @param json
     * @return
     */
    public static String postJSON(String url, String json) {
        return postJSON(url, null, json, null);
    }

    public static String postJSON(String url, Map<String, String> headers, String json) {
        return postJSON(url, headers, json, null);
    }

    /**
     * json方式发送请求，返回字符串
     *
     * @param url
     * @param headers 请求头
     * @param json    request body，json格式字符串
     * @return
     */
    public static String postJSON(String url, Map<String, String> headers, String json, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        HttpEntity httpEntity = new StringEntity(json, charset);
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json, */*");
        return post(url, httpEntity, headers, charset);
    }

    public static InputStream postJSONReturnStream(String url, String json) {
        return postJSONReturnStream(url, null, json, null);
    }

    public static InputStream postJSONReturnStream(String url, Map<String, String> headers, String json) {
        return postJSONReturnStream(url, headers, json, null);
    }

    /**
     * json方式发送请求，返回字节流
     *
     * @param url
     * @param headers 请求头
     * @param json    request body，json格式字符串
     * @return
     */
    public static InputStream postJSONReturnStream(String url, Map<String, String> headers, String json, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        HttpEntity httpEntity = new StringEntity(json, charset);
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", "application/json");
//        headers.put("Accept", "application/json, */*");//不指定即可
        return post(url, httpEntity, headers);
    }

    public static String postFormWithFile(String url, Map<String, Object> params, Map<String, String> fileParams) {
        return doPostFormWithFile(url, null, params, fileParams, "multipart/form-data", null);
    }

    public static String postFormWithFile(String url, Map<String, String> headers, Map<String, Object> params, Map<String, String> fileParams, String charset) {
        return doPostFormWithFile(url, headers, params, fileParams, "multipart/form-data", charset);
    }

    public static String postForm(String url, Map<String, Object> params) {
        return doPostForm(url, null, params, "application/x-www-form-urlencoded", null);
    }

    public static String postForm(String url, Map<String, String> headers, Map<String, Object> params, String charset) {
        return doPostForm(url, headers, params, "application/x-www-form-urlencoded", charset);
    }

    /**
     * 表单形式发送请求，返回字符串
     *
     * @param url
     * @param headers
     * @param params
     * @param contentType
     * @param charset
     * @return
     */
    public static String doPostForm(String url, Map<String, String> headers, Map<String, Object> params, String contentType, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        List<NameValuePair> formParams = new ArrayList<>();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            formParams.add(new BasicNameValuePair(entry.getKey(), String.valueOf(entry.getValue())));
        }
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", contentType);
        headers.put("Accept", "application/json, */*");
        HttpEntity formEntity = new UrlEncodedFormEntity(formParams, Charset.forName(charset));
        return post(url, formEntity, headers, charset);
    }

    public static InputStream postFormReturnStream(String url, Map<String, Object> params) {
        return doPostFormReturnStream(url, null, params, "application/x-www-form-urlencoded", null);
    }

    public static InputStream postFormReturnStream(String url, Map<String, String> headers, Map<String, Object> params, String charset) {
        return doPostFormReturnStream(url, headers, params, "application/x-www-form-urlencoded", charset);
    }

    /**
     * 表单形式发送请求，返回字节流
     *
     * @param url
     * @param headers
     * @param params
     * @param contentType
     * @param charset
     * @return
     */
    public static InputStream doPostFormReturnStream(String url, Map<String, String> headers, Map<String, Object> params, String contentType, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        List<NameValuePair> formParams = new ArrayList<>();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            formParams.add(new BasicNameValuePair(entry.getKey(), String.valueOf(entry.getValue())));
        }
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", contentType);
//        headers.put("Accept", "*/*");//不指定即可
        HttpEntity formEntity = new UrlEncodedFormEntity(formParams, Charset.forName(charset));
        return post(url, formEntity, headers);
    }

    /**
     * 表单形式发送请求，返回json
     *
     * @param url
     * @param headers     请求头
     * @param params      普通表单参数
     * @param fileParams  文件参数，key是input的name，value是文件的绝对路径
     * @param contentType
     * @param charset
     * @return
     */
    public static String doPostFormWithFile(String url, Map<String, String> headers, Map<String, Object> params, Map<String, String> fileParams, String contentType, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", contentType);
        headers.put("Accept", "application/json, */*");
        MultipartEntityBuilder multipartEntityBuilder = MultipartEntityBuilder.create();
        for (Map.Entry<String, String> entry : fileParams.entrySet()) {
            multipartEntityBuilder.addBinaryBody(entry.getKey(), new File(entry.getValue()));
        }
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            multipartEntityBuilder.addTextBody(entry.getKey(), String.valueOf(entry.getValue()));
        }
        HttpEntity formEntity = multipartEntityBuilder.build();
        return post(url, formEntity, headers, charset);
    }

    /**
     * xml方式发送请求，返回字符串（未知格式）
     *
     * @param url
     * @param headers 请求头
     * @param params  request body，xml格式字符串
     * @param charset
     * @return
     */
    public static String postXML(String url, Map<String, String> headers, String params, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        HttpEntity httpEntity = new StringEntity(params, charset);
        headers = null == headers ? new HashMap<>() : headers;
        headers.put("Content-Type", "application/x-fox");
        headers.put("connection", "close");
        headers.put("user-agent", "gSOAP/2.7");
        headers.put("dont_redispatch", "1");
        return post(url, httpEntity, headers, charset);
    }

    private static String get(String url, Map<String, String> headers, String charset) {
        HttpGet httpGet = new HttpGet(url);
        if (null != headers) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpGet.addHeader(entry.getKey(), entry.getValue());
            }
        }
        CloseableHttpResponse response = execute(httpGet);
        return transfer(response, charset);
    }

    private static InputStream get(String url, Map<String, String> headers) {
        HttpGet httpGet = new HttpGet(url);
        if (null != headers) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpGet.addHeader(entry.getKey(), entry.getValue());
            }
        }
        CloseableHttpResponse response = execute(httpGet);
        return transfer(response);
    }

    private static String post(String url, HttpEntity httpEntity, Map<String, String> headers, String charset) {
        HttpPost httpPost = new HttpPost(url);
        if (null != headers) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpPost.addHeader(entry.getKey(), entry.getValue());
            }
        }
        httpPost.setEntity(httpEntity);
        CloseableHttpResponse response = execute(httpPost);
        return transfer(response, charset);
    }

    private static InputStream post(String url, HttpEntity httpEntity, Map<String, String> headers) {
        HttpPost httpPost = new HttpPost(url);
        if (null != headers) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpPost.addHeader(entry.getKey(), entry.getValue());
            }
        }
        httpPost.setEntity(httpEntity);
        CloseableHttpResponse response = execute(httpPost);
        return transfer(response);
    }

    /**
     * 响应码非200，直接抛出异常
     */
    private static String transfer(CloseableHttpResponse response, String charset) {
        StatusLine statusLine = response.getStatusLine();
        if (statusLine.getStatusCode() == HttpStatus.SC_OK) {
            try {
                //WARNING:如果响应head的content-type中带有charset，则这里传入的charset无效
                return EntityUtils.toString(response.getEntity(), Charset.forName(charset));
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

    private static InputStream transfer(CloseableHttpResponse response) {
        StatusLine statusLine = response.getStatusLine();
        if (statusLine.getStatusCode() == HttpStatus.SC_OK) {
            try {
                return response.getEntity().getContent();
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

    private static CloseableHttpResponse execute(HttpRequestBase httpRequestBase) {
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
     * @param fileParams key是input的name，value是文件路径
     * @return
     */
    public static String uploadFile(String url, Map<String, String> fileParams) {
        return uploadFile(url, fileParams, null, null, null);
    }

    /**
     * 文件上传
     *
     * @param url
     * @param fileParams key是input的name，value是文件路径
     * @param headers    请求头
     * @param params     form表单的其他参数
     * @param charset    编码
     * @return
     */
    public static String uploadFile(String url, Map<String, String> fileParams, Map<String, String> headers, Map<String, String> params, String charset) {
        if (null == charset) charset = DEFAULT_CHARSET;
        //builder会自动创建Content-Type:multipart/form-data
        MultipartEntityBuilder builder = MultipartEntityBuilder.create();
        for (Map.Entry<String, String> entry : fileParams.entrySet()) {
            File file = new File(entry.getValue());
            if (!file.exists()) {
                throw new CommonException(CommonCodeEnum.FILE_NOT_EXISTS);
            }
            builder.addBinaryBody(entry.getKey(), file, ContentType.MULTIPART_FORM_DATA, file.getName());
        }
        if (null != params) {
            for (Map.Entry<String, String> entry : params.entrySet()) {
                builder.addTextBody(entry.getKey(), entry.getValue());
            }
        }
        HttpEntity fileEntity = builder.build();
        return post(url, fileEntity, headers, charset);
    }

    /**
     * 文件下载
     *
     * @param url
     * @param path 文件保存路径
     * @return
     */
    public static boolean downloadFile(String url, String path) {
        return downloadFile(url, path, null);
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
            CloseableHttpResponse response = execute(httpGet);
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
     * 如果有证书，则必须把证书放在classpath下
     */
    public static CloseableHttpClient acceptsUntrustedCertsHttpClient()
            throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException, IOException, CertificateException, NoSuchProviderException {
        HttpClientBuilder b = HttpClientBuilder.create();

        KeyStore keyStore = KeyStore.getInstance("JKS");
        for (String cerFileName : DEFAULT_CER_FILE_NAME_ARRAY) {
            InputStream is = HttpClientUtil.class.getClassLoader().getResourceAsStream(cerFileName);
            if (null != is) {
                //keyStore的默认密码就是changeit
                keyStore.load(is, "changeit".toCharArray());
            }
        }
        // setup a Trust Strategy that allows all certificates.
        SSLContext sslContext = new SSLContextBuilder().loadTrustMaterial(keyStore, (arg0, arg1) -> true).build();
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
        //是否配置retry
//        b.setRetryHandler();

        // finally, build the HttpClient;
        // -- done!
        CloseableHttpClient client = b.setDefaultRequestConfig(createRequestConfig()).build();

        return client;
    }

    private static RequestConfig requestConfig;

    private static RequestConfig createRequestConfig() {
        //SocketTimeout指的是两个相邻的数据包的间隔超时时间,比如下载一个比较大的文件,就算耗时很长也不会中断,但是如果两次响应时间间隔超过这个值就会报错
        //ConnectTimeout客户端和服务端建立连接的超时时间,这里最大只能是21s,因为操作系统的tcp进行三次握手时,有它自己的超时时间,即便设置100s也是在21s后报错
        //ConnectionRequestTimeout从连接池获取连接的timeout
        if (null == requestConfig) {
            requestConfig = RequestConfig.custom().setSocketTimeout(10000).setConnectTimeout(5000).setConnectionRequestTimeout(5000).build();
        }
        return requestConfig;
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
