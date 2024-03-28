package org.justing.commons.web.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

/**
 * 此文件存在的唯一的意义就是放一个下载的示例方法
 * @author lzs
 * @Date 2024/3/28 14:48
 **/
public class DownloadController {

    /**
     * 如果文件存在在云存储服务器，则此请求是多余的
     *
     * @param fileName
     * @return
     */
    @GetMapping("download/{fileName}")
    public ResponseEntity<StreamingResponseBody> download(@PathVariable String fileName) {
        StreamingResponseBody body = outputStream -> {
            //把excel文件写入到outputStream中
        };
        String filename = System.nanoTime() + ".xlsx";
        return ResponseEntity.ok().contentType(MediaType.parseMediaType("application/vnd.mx-excel"))
                .header("Content-Disposition", "attachment;filename=" + filename).body(body);
    }

}
