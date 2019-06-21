package org.justing.commons.component;

import com.aliyun.oss.OSSClient;
import com.aliyun.oss.model.OSSObject;
import com.aliyun.oss.model.OSSObjectSummary;
import com.aliyun.oss.model.ObjectListing;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * oss公共服务类
 * WARN:因oss sdk里代码有问题，如果此类使用spring model factory管理，在debug模式下会一直打印无法关闭空闲的httpclient connection
 * @author liuzhangsheng
 * @create 2019/3/12
 */
//@Component
@Slf4j
public class OSSComponent {

//    @Value("${aliyun.oss.endpoint}")
    private String endpoint;
//    @Value("${aliyun.oss.accessKeyId}")
    private String accessKeyId;
//    @Value("${aliyun.oss.accessKeySecret}")
    private String accessKeySecret;
//    @Value("${aliyun.oss.commonBucketName}")
    private String bucketName;
    private OSSClient ossClient;

//    @PostConstruct
    public void init(String endpoint, String accessKeyId, String accessKeySecret, String bucketName){
        ossClient = new OSSClient(endpoint, accessKeyId, accessKeySecret);
        this.bucketName = bucketName;
    }

    /**
     * 文件上传至oss
     * @param filePath 待上传的文件路径
     * @param objectName 文件名，传null则从filePath中解析
     * @return
     */
    public String upload(String filePath, String objectName){
        File file = new File(filePath);
        if (!file.exists()) {
            throw new CommonException(CommonCodeEnum.FILE_NOT_EXISTS);
        }
        //不传fileName则从filePath中解析
        if (null == objectName) {
            objectName = file.getName().substring(0, file.getName().lastIndexOf("."));
        }

        //putObject(String bucketName, String key, InputStream input, ObjectMetadata metadata)
        // 上传内容到指定的存储空间（bucketName）并保存为指定的文件名称（objectName）。
        ossClient.putObject(bucketName, objectName, file);
        return generateUrl(bucketName, objectName);
    }

    /**
     * 文件上传
     * @param input 文件输入流
     * @param objectName 文件名，不能为空
     * @param fileURLPrefix 文件访问路径的前缀
     * @return
     */
    public String upload(InputStream input, String objectName, String fileURLPrefix){
        ossClient.putObject(bucketName, objectName, input, null);
        if (StringUtils.isNotBlank(fileURLPrefix)) {
            if (!fileURLPrefix.endsWith("/") && !objectName.startsWith("/")) {
                objectName = "/" + objectName;
            }
            return fileURLPrefix + objectName;
        }
        return generateUrl(bucketName, objectName);
    }

    private String generateUrl(String bucketName, String objectName) {
        // 设置URL过期时间为10年
        Date expiration = new Date(new Date().getTime() + 3600 * 1000 * 24 * 365 * 10);
        // 生成以GET方法访问的签名URL，访客可以直接通过浏览器访问相关内容。
        URL url = ossClient.generatePresignedUrl(bucketName, objectName, expiration);
        if (null != url) {
            return url.toString();
        }
        return null;
    }

    /**
     * 文件下载
     * @param objectName 文件名（包含文件后缀）
     * @param fileSavePath 文件保存路径
     * @return
     */
    public boolean download(String objectName, String fileSavePath){
        // 调用ossClient.getObject返回一个OSSObject实例，该实例包含文件内容及文件元信息。
        OSSObject ossObject = ossClient.getObject(bucketName, objectName);
        // 调用ossObject.getObjectContent获取文件输入流，可读取此输入流获取其内容。
        InputStream content = ossObject.getObjectContent();
        if (content != null) {
            try {
                FileUtils.copyInputStreamToFile(content, new File(fileSavePath));
                return true;
            } catch (IOException e) {
                log.error(e.getMessage(), e);
                throw new CommonException(CommonCodeEnum.FILE_NOT_EXISTS, e);
            } finally {
                try {
                    // 数据读取完成后，获取的流必须关闭，否则会造成连接泄漏，导致请求无连接可用，程序无法正常工作。
                    content.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    //do nothing
                }
            }
        }
        return false;
    }

    public List<String> list(){
        ObjectListing objectListing = ossClient.listObjects(bucketName);
        List<OSSObjectSummary> objectSummary = objectListing.getObjectSummaries();
        List<String> list = new ArrayList<>();
        for (OSSObjectSummary object : objectSummary) {
            System.out.println("\t" + object.getKey());
            list.add(object.getKey());
        }
        return list;
    }

    public boolean delete(String objectName){
        ossClient.deleteObject(bucketName, objectName);
        ossClient.shutdown();
        return true;
    }

    public void close(){
        ossClient.shutdown();
    }

}
