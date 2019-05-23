//package org.justing.commons.util.http;
//
//import com.test.util.JsonUtils;
//import org.apache.commons.lang3.ObjectUtils;
//import org.apache.http.Header;
//import org.apache.http.HttpEntity;
//import org.apache.http.HttpStatus;
//import org.apache.http.client.methods.CloseableHttpResponse;
//import org.apache.http.client.methods.HttpPost;
//import org.apache.http.config.Registry;
//import org.apache.http.config.RegistryBuilder;
//import org.apache.http.conn.socket.ConnectionSocketFactory;
//import org.apache.http.conn.socket.PlainConnectionSocketFactory;
//import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
//import org.apache.http.entity.StringEntity;
//import org.apache.http.impl.client.CloseableHttpClient;
//import org.apache.http.impl.client.HttpClients;
//import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
//import org.apache.http.util.EntityUtils;
//
//import javax.net.ssl.*;
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.IOException;
//import java.security.*;
//import java.security.cert.CertificateException;
//import java.util.Iterator;
//import java.util.Map;
//import java.util.Set;
//
//public class SendHttps {
//    private static String keyStorePath ;
//    private static String keyStorePassword ;
//    private static String keyStoreType ;
//    private static String trustStorePath ;
//    private static String trustStorePassword ;
//    private static String trustStoreType;
//
//    public static String sendToHttps(String reqMsg, String url, Map<String, String> headMap) {
//        //初始化KeyManager
//        KeyManagerFactory keyFactory = null;
//        try {
//            keyFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
//            KeyStore keystore = KeyStore.getInstance(keyStoreType);
//            keystore.load(new FileInputStream(new File(keyStorePath)), null);
//            keyFactory.init(keystore, keyStorePassword.toCharArray());
//
//        } catch (NoSuchAlgorithmException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (KeyStoreException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (CertificateException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (FileNotFoundException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (IOException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (UnrecoverableKeyException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//        KeyManager[] keyManagers = keyFactory.getKeyManagers();
//        //初始化Trust Manager
//        log.info("keyFactory ="+keyFactory);
//        TrustManagerFactory trustFactory = null;
//
//        try {
//            trustFactory = TrustManagerFactory.getInstance("SunX509");
//        } catch (NoSuchAlgorithmException e1) {
//            // TODO Auto-generated catch block
//            e1.printStackTrace();
//        }
//
//        KeyStore tsstore;
//        try {
//            tsstore = KeyStore.getInstance(trustStoreType);
//            tsstore.load(new FileInputStream(new File(trustStorePath)), trustStorePassword.toCharArray());
//            trustFactory.init(tsstore);
//        } catch (KeyStoreException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (NoSuchAlgorithmException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (CertificateException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (FileNotFoundException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (IOException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//
//        TrustManager[] trustManagers = trustFactory.getTrustManagers();
//        //注册HtpClient
//        SSLContext sslContext = null;
//        try {
//            sslContext = SSLContext.getInstance("TLS");
//            sslContext.init(keyManagers, trustManagers, null);
//        } catch (NoSuchAlgorithmException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        } catch (KeyManagementException e) {
//            // TODO Auto-generated catch block
//            e.printStackTrace();
//        }
//
//        //设置规则限制
//        SSLConnectionSocketFactory ssf = new SSLConnectionSocketFactory(sslContext,
//                new String[]{"TLSv1","TLSv1.1","TLSv1.2"},null,
//                new HttpsHostnameVerifier());
//        //注册
//        Registry<ConnectionSocketFactory> socketFactoryRegistry = null;
//        socketFactoryRegistry = RegistryBuilder.<ConnectionSocketFactory> create()
//                .register("http", PlainConnectionSocketFactory.INSTANCE)
//                .register("https", ssf).build();
//        //池化管理
//        PoolingHttpClientConnectionManager connManager = new PoolingHttpClientConnectionManager(socketFactoryRegistry);
//        //创建httpClient
//        CloseableHttpClient httpClient;
//        httpClient = HttpClients.custom().setConnectionManager(connManager).build();
//
//        //设置httpPost
//        HttpPost httpPost = new HttpPost(url);
//        if ((!headMap.isEmpty()) && (headMap.size() > 0)) {
//            Set<String> keys = headMap.keySet();
//            for (Iterator<String> i = keys.iterator(); i.hasNext(); ) {
//                String key = ObjectUtils.toString(i.next());
//                if("host".equals(key)){
//                    continue;
//                }else{
//                    httpPost.addHeader(key, (String)headMap.get(key));
//                }
//            }
//        }
//        StringEntity reqEntity = new StringEntity(reqMsg, "UTF-8");
//
//        Header[] types = httpPost.getHeaders("Content-Type");
//        if ((types == null) || (types.length < 1)) {
//            httpPost.addHeader("Content-Type", "application/json;charset=utf-8");
//        }
//
//        httpPost.setEntity(reqEntity);
//        CloseableHttpResponse response;
//        try {
//            response = httpClient.execute(httpPost);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//        int statusCode = response.getStatusLine().getStatusCode();
//        if (statusCode != HttpStatus.SC_OK) {
//            httpPost.abort();
//            return JsonUtils.setError("Fail to connect . response code = " + statusCode + ". error.");
//        }
//
//        HttpEntity entity = response.getEntity();
//        String result = null;
//        try {
//            if (entity != null) {
//                result = EntityUtils.toString(entity, "utf-8");
//            }
//            EntityUtils.consume(entity);
//            response.close();
//        } catch (Exception e) {
//            log.error("Change charset to utf-8 error.");
//            return JsonUtils.setError("Change charset to utf-8 error.");
//        }
//        return result;
//    }
//}