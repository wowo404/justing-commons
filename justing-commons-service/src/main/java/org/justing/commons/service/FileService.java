package org.justing.commons.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.justing.commons.component.OSSComponent;
import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;
import org.justing.commons.model.FileResp;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * file service
 *
 * @author liuzhangsheng
 * @create 2019/4/13
 */
@Slf4j
@Service
public class FileService {

    @Value("${spring.application.name}")
    private String projectName;
    @Value("${file.temp.path}")
    private String tempPath;
    @Value("${oss.endpoint}")
    private String endpoint;
    @Value("${oss.accessKeyId}")
    private String accessKeyId;
    @Value("${oss.accessKeySecret}")
    private String accessKeySecret;
    @Value("${oss.bucketName}")
    private String commonBucketName;
    @Value("${oss.fileURLPrefix}")
    private String fileURLPrefix;
    private static OSSComponent ossComponent = new OSSComponent();

    /**
     * 文件上传
     * @param files
     * @param type 操作类型，0-原图，1-等比例缩放，2-裁剪
     * @return
     */
    public List<FileResp> upload(List<MultipartFile> files, Integer type){
        List<FileResp> list = new ArrayList<>(files.size());
        for (MultipartFile file : files) {
            list.add(upload(file, type));
        }
        return list;
    }

    //并发情况下，只有一个文件上传成功，报的是连接异常，被关闭了，这可能跟ossComponent是类变量有关
    //所以这里加上synchronized，但这并不是很好的解决办法
    public synchronized FileResp upload(MultipartFile file, Integer type) {
        if (null == file || file.isEmpty() || StringUtils.isBlank(file.getOriginalFilename())) {
            throw new CommonException(CommonCodeEnum.UPLOAD_FILE_IS_EMPTY);
        }
        FileResp fileResp = new FileResp();
        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
        if (StringUtils.isBlank(suffix)) {
            suffix = file.getName().substring(file.getName().lastIndexOf(".") + 1);
        }
        if (StringUtils.isBlank(suffix)) {
            throw new CommonException(CommonCodeEnum.GET_FILE_SUFFIX_FAILURE);
        }
        //OSS中的目录/文件夹概念:
        //https://help.aliyun.com/knowledge_detail/39527.html?spm=a2c4g.11186623.2.13.5f9f20begbtAMC
        //生成文件名
        String fileName = projectName + "/" + suffix + "/" + System.nanoTime() + "." + suffix;
        try {
            String webPath = "";
            if (type == 0) {
                ossComponent.init(endpoint, accessKeyId, accessKeySecret, commonBucketName, fileURLPrefix);
                webPath = ossComponent.upload(file.getInputStream(), fileName);
            } else if (type == 1) {//缩放
                ossComponent.init(endpoint, accessKeyId, accessKeySecret, commonBucketName, fileURLPrefix, 690, 349, 90);
                webPath = ossComponent.uploadResize(file.getInputStream(), fileName);
            } else if (type == 2) {//裁剪
                ossComponent.init(endpoint, accessKeyId, accessKeySecret, commonBucketName, fileURLPrefix, 690, 349, 90);
                webPath = ossComponent.uploadCut(file.getInputStream(), fileName);
            }

            fileResp.setOriginalFileName(originalFilename);
            fileResp.setFileName(fileName);
            fileResp.setWebPath(webPath);
            fileResp.setSuffix(suffix);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new CommonException(CommonCodeEnum.DOWNLOAD_FILE_FAILURE, e);
        } finally {
            ossComponent.close();
        }
        return fileResp;
    }

}
