package org.justing.commons.util.http;

import org.justing.commons.exception.CommonException;

import javax.net.ssl.*;
import java.io.*;
import java.net.*;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 使用jdk原生的api实现的http和https请求
 * 了解URLConnection的文章：https://www.cnblogs.com/shijiaqi1066/p/3753224.html
 */
public class JDKHttpUtil {

    public static String get(String url, Map<String, Object> headers, Map<String, Object> urlParams) {
        if (null == headers) {
            headers = new HashMap<>();
        }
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
        return send(url, "GET", headers, null);
    }

    public static String postFormWithFile(String url, Map<String, Object> headers, Map<String, Object> formBody){
        return doPostForm(url, headers, formBody, "multipart/form-data");
    }

    public static String postForm(String url, Map<String, Object> headers, Map<String, Object> formBody){
        return doPostForm(url, headers, formBody, "application/x-www-form-urlencoded");
    }

    private static String doPostForm(String url, Map<String, Object> headers, Map<String, Object> formBody, String contentType) {
        if (null == headers) {
            headers = new HashMap<>();
        }
        headers.put("content-type", contentType);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : formBody.entrySet()) {
            sb.append(entry.getKey()).append("=").append(encode(entry.getValue()));
        }
        return send(url, "POST", headers, sb.toString());
    }

    public static String postJson(String url, Map<String, Object> headers, String json) {
        if (null == headers) {
            headers = new HashMap<>();
        }
        headers.put("content-type", "application/json;charset=utf-8");
        return send(url, "POST", headers, json);
    }

    private static String send(String url, String method, Map<String, Object> headers, String body) {
        HttpURLConnection connection = getConnection(url, method, headers);
        OutputStream os = null;
        BufferedWriter bw = null;
        InputStream is = null;
        BufferedReader br = null;
        try {
            if (!"GET".equals(method)) {
                os = connection.getOutputStream();
                bw = new BufferedWriter(new OutputStreamWriter(os));
                bw.write(body);
            }

            int responseCode = connection.getResponseCode();
            if (responseCode >= 400) {
                is = connection.getErrorStream();
            } else {
                is = connection.getInputStream();
            }
            Map<String, List<String>> headerFields = connection.getHeaderFields();//获取到所有的响应头
            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
//            获取您需要的头信息，如cookie等，cookie的key是Set-Cookie
                if (entry.getKey().equals("Set-Cookie")) {}
            }
            br = new BufferedReader(new InputStreamReader(is));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        } catch (IOException e) {
            e.printStackTrace();
            throw new CommonException(e);
        } finally {
            try {
                if (null != bw) {
                    bw.close();
                }
                if (null != os) {
                    os.close();
                }
                if (null != br) {
                    br.close();
                }
                if (null != is) {
                    is.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
                //do nothing
            }
        }

    }

    private static HttpURLConnection getConnection(String url, String method, Map<String, Object> headers) {
        try {
            URL urlObj = new URL(url);
            HttpURLConnection connection = (HttpURLConnection) urlObj.openConnection();
            if ("https".equals(urlObj.getProtocol())) {
                //jdk1.8默认TLSv1.2，所以用SSLContext.getDefault()也是一样
                SSLContext sslContext = SSLContext.getInstance("TLSv1.2");
                sslContext.init(null, new TrustManager[]{new TrustAnyX509ExtendedTrustManager()}, new java.security.SecureRandom());
                ((HttpsURLConnection) connection).setSSLSocketFactory(sslContext.getSocketFactory());
                ((HttpsURLConnection) connection).setHostnameVerifier(new TrustAnyHostnameVerifier());
            }
            //例：Web浏览器可能需要访问用户名和口令。
            // 该字段表示是否允许与用户交互。默认为false，即不允许交互。该值只能在URLConnection连接前设置。
//            connection.setAllowUserInteraction();
            //该字段指示了将放置If-Modified-Since首部字段中的日期（格林威治标准时间1970年1月1日子夜后的毫秒数）。
            connection.setIfModifiedSince(new Date().getTime());
            connection.setUseCaches(true);//是否可以在缓存可用时使用缓存。
            connection.setConnectTimeout(5000);//连接超时设置为5秒，0为永不超时
            connection.setDoInput(true);//默认是true
            if (!"GET".equals(method)) {
                connection.setDoOutput(true);//默认是false，get方式不需要DoOutput，此处需要手动设置，如果是GET方式，DoOutput又为true，会自动变为POST方式
            }
            connection.setReadTimeout(5000);//读取超时设置为5秒，0为永不超时
            connection.setRequestMethod(method);
            //设置请求头
            for (Map.Entry<String, Object> entry : headers.entrySet()) {
                connection.setRequestProperty(entry.getKey(), String.valueOf(entry.getValue()));
            }
            connection.connect();
            return connection;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            throw new CommonException(e);
        } catch (IOException e) {
            e.printStackTrace();
            throw new CommonException(e);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            throw new CommonException(e);
        } catch (KeyManagementException e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

    private static class TrustAnyX509ExtendedTrustManager extends X509ExtendedTrustManager {
        @Override
        public void checkClientTrusted(X509Certificate[] x509Certificates, String s, Socket socket) throws CertificateException {

        }

        @Override
        public void checkServerTrusted(X509Certificate[] x509Certificates, String s, Socket socket) throws CertificateException {

        }

        @Override
        public void checkClientTrusted(X509Certificate[] x509Certificates, String s, SSLEngine sslEngine) throws CertificateException {

        }

        @Override
        public void checkServerTrusted(X509Certificate[] x509Certificates, String s, SSLEngine sslEngine) throws CertificateException {

        }

        @Override
        public void checkClientTrusted(X509Certificate[] x509Certificates, String s) throws CertificateException {

        }

        @Override
        public void checkServerTrusted(X509Certificate[] x509Certificates, String s) throws CertificateException {

        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    private static class TrustAnyHostnameVerifier implements HostnameVerifier {
        @Override
        public boolean verify(String s, SSLSession sslSession) {
            return true;
        }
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
