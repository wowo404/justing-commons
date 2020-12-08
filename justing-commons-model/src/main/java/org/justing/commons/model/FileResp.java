package org.justing.commons.model;

import lombok.Data;

/**
 * file resp
 *
 * @author liuzhangsheng
 * @create 2019/4/13
 */
@Data
public class FileResp {
    private String webPath;//web访问路径
    private String absolutePath;//文件保存在服务器上的绝对路径
    private String relativePath;//文件保存在服务器上的相对路径
    private String fileName;//文件名
    private String originalFileName;//上传过来的原始文件名
    private String suffix;//文件后缀
}
