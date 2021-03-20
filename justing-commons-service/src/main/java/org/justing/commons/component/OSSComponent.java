package org.justing.commons.component;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.common.utils.BinaryUtil;
import com.aliyun.oss.model.*;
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
import java.util.Formatter;
import java.util.List;

/**
 * oss公共服务类
 * WARN:因oss sdk里代码有问题，如果此类使用spring model factory管理，在debug模式下会一直打印无法关闭空闲的httpclient connection
 *
 * @author liuzhangsheng
 * @create 2019/3/12
 */
//@Component
@Slf4j
public class OSSComponent {

    private OSS ossClient;
    private String bucketName;
    //文件访问路径的前缀，这是指定了其他的访问路径，比如自定义网站名
    private String fileURLPrefix;
    // 目标宽度
    private int targetWidth;
    // 目标高度
    private int targetHeight;
    // 目标质量
    private int targetQuality;

    //    @PostConstruct
    public void init(String endpoint, String accessKeyId, String accessKeySecret, String bucketName, String fileURLPrefix) {
        ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        this.bucketName = bucketName;
        this.fileURLPrefix = fileURLPrefix;
    }

    public void init(String endpoint, String accessKeyId, String accessKeySecret,
                     String bucketName, String fileURLPrefix, int targetWidth, int targetHeight, int targetQuality) {
        ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
        this.bucketName = bucketName;
        this.fileURLPrefix = fileURLPrefix;
        this.targetWidth = targetWidth;
        this.targetHeight = targetHeight;
        this.targetQuality = targetQuality;
    }

    /**
     * 文件上传至oss
     *
     * @param filePath   待上传的文件路径
     * @param objectName 文件名，传null则从filePath中解析
     * @return
     */
    public String upload(String filePath, String objectName) {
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
        if (StringUtils.isNotBlank(fileURLPrefix)) {
            if (!fileURLPrefix.endsWith("/") && !objectName.startsWith("/")) {
                objectName = "/" + objectName;
            }
            return fileURLPrefix + objectName;
        }
        return generateUrl(bucketName, objectName);
    }

    /**
     * 文件上传
     *
     * @param input      文件输入流
     * @param objectName 文件名，不能为空
     * @return
     */
    public String upload(InputStream input, String objectName) {
        ossClient.putObject(bucketName, objectName, input, null);
        if (StringUtils.isNotBlank(fileURLPrefix)) {
            if (!fileURLPrefix.endsWith("/") && !objectName.startsWith("/")) {
                objectName = "/" + objectName;
            }
            return fileURLPrefix + objectName;
        }
        return generateUrl(bucketName, objectName);
    }

    /**
     * 上传并剪裁指定大小
     *
     * @param inStream
     * @param objectName
     * @return
     */
    public String uploadCut(InputStream inStream, String objectName) {
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(getContentType(objectName));
        // 上传文件
        ossClient.putObject(bucketName, objectName, inStream, metadata);
        try {
            if (inStream != null) {
                inStream.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new CommonException(CommonCodeEnum.ERROR_GET_UPLOAD_FILE_STREAM);
        }
        this.cupImage(objectName, targetWidth, targetHeight, targetQuality);
        if (StringUtils.isNotBlank(fileURLPrefix)) {
            if (!fileURLPrefix.endsWith("/") && !objectName.startsWith("/")) {
                objectName = "/" + objectName;
            }
            return fileURLPrefix + objectName;
        }
        return this.generateUrl(bucketName, objectName);
    }

    /**
     * 上传并以指定宽度进行缩放
     *
     * @param inStream
     * @param objectName
     * @return
     */
    public String uploadResize(InputStream inStream, String objectName) {
        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentType(getContentType(objectName));
        // 上传文件
        ossClient.putObject(bucketName, objectName, inStream);
        try {
            if (inStream != null) {
                inStream.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new CommonException(CommonCodeEnum.ERROR_GET_UPLOAD_FILE_STREAM);
        }
        this.resizeImage(objectName, targetWidth, targetQuality);
        if (StringUtils.isNotBlank(fileURLPrefix)) {
            if (!fileURLPrefix.endsWith("/") && !objectName.startsWith("/")) {
                objectName = "/" + objectName;
            }
            return fileURLPrefix + objectName;
        }
        return this.generateUrl(bucketName, objectName);
    }

    /**
     * 以原宽度剪裁指定大小，并进行压缩处理
     *
     * @param objectName 文件位置
     * @param width      宽度
     * @param height     高度
     * @param quality    质量
     */
    public void cupImage(String objectName, int width, int height, int quality) {
        // 将图片以中心剪裁宽width，高height。
        StringBuilder sbStyle = new StringBuilder();
        String styleType = "image/resize,m_fill," + "h_" + height + ",w_" + width + ",0/quality,q_" + quality + "/format,jpg";
        // 拼接剪裁字符串
        Formatter styleFormatter = new Formatter(sbStyle);
        styleFormatter.format("%s|sys/saveas,o_%s,b_%s", styleType,
                BinaryUtil.toBase64String(objectName.getBytes()),
                BinaryUtil.toBase64String(bucketName.getBytes()));
        ProcessObjectRequest request = new ProcessObjectRequest(bucketName, objectName, sbStyle.toString());
        ossClient.processObject(request);
    }

    /**
     * 以原宽度进行等比缩放
     *
     * @param objectName 文件位置
     * @param width      宽度
     * @param quality    质量
     */
    public void resizeImage(String objectName, int width, int quality) {
        // 将图片以中心剪裁宽width，高height。
        StringBuilder sbStyle = new StringBuilder();
        String styleType = "image/resize,m_mfit," + "w_" + width + ",0/quality,q_" + quality + "/format,jpg";
        // 拼接剪裁字符串
        Formatter styleFormatter = new Formatter(sbStyle);
        styleFormatter.format("%s|sys/saveas,o_%s,b_%s", styleType,
                BinaryUtil.toBase64String(objectName.getBytes()),
                BinaryUtil.toBase64String(bucketName.getBytes()));
        ProcessObjectRequest request = new ProcessObjectRequest(bucketName, objectName, sbStyle.toString());
        ossClient.processObject(request);
    }

    private String generateUrl(String bucketName, String objectName) {
        // 设置URL过期时间为10年
        Date expiration = new Date(new Date().getTime() + 3600 * 1000 * 24 * 365 * 10);
        // 生成以GET方法访问的签名URL，访客可以直接通过浏览器访问相关内容。
        URL url = ossClient.generatePresignedUrl(bucketName, objectName, expiration);
        if (null != url) {
            return url.toString();
        }
        throw new CommonException(CommonCodeEnum.UPLOAD_FILE_ERROR_GET_URL);
    }

    /**
     * 判断OSS服务文件上传时文件的contentType
     *
     * @param objectName 文件后缀
     * @return String
     */
    public static String getContentType(String objectName) {
        String filenameExtension = objectName.substring(objectName.lastIndexOf(".") + 1);
        if (filenameExtension.equalsIgnoreCase("jpeg") || filenameExtension.equalsIgnoreCase("jpg")
                || filenameExtension.equalsIgnoreCase("png")) {
            return "image/jpeg";
        }
        throw new CommonException(CommonCodeEnum.SUPPORT_IMAGE_TYPE_ERROR);
    }

    /**
     * 文件下载
     *
     * @param objectName   文件名（包含文件后缀）
     * @param fileSavePath 文件保存路径
     * @return
     */
    public boolean download(String objectName, String fileSavePath) {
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

    public List<String> list() {
        ObjectListing objectListing = ossClient.listObjects(bucketName);
        List<OSSObjectSummary> objectSummary = objectListing.getObjectSummaries();
        List<String> list = new ArrayList<>();
        for (OSSObjectSummary object : objectSummary) {
            System.out.println("\t" + object.getKey());
            list.add(object.getKey());
        }
        return list;
    }

    public boolean delete(String objectName) {
        if (null != ossClient) {
            ossClient.deleteObject(bucketName, objectName);
            ossClient.shutdown();
            return true;
        } else {
            return false;
        }
    }

    public void close() {
        if (null != ossClient) {
            ossClient.shutdown();
        }
    }

}
