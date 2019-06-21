package org.justing.commons.web.controller;

import lombok.extern.slf4j.Slf4j;
import org.justing.commons.model.Response;
import org.justing.commons.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

/**
 * 文件上传下载controller
 *
 * @author liuzhangsheng
 * @create 2019/3/31
 */
@RequestMapping("file")
@RestController
@Slf4j
public class FileController {

    @Autowired
    private FileService fileService;

    @PostMapping("upload")
    public Response upload(MultipartFile file){
        return Response.ok(fileService.upload(file));
    }

    @GetMapping("download")
    public ResponseEntity<StreamingResponseBody> download(){
        StreamingResponseBody body = outputStream -> {
            //把excel文件写入到outputStream中
        };
        String filename = System.nanoTime() + ".xlsx";
        return ResponseEntity.ok().contentType(MediaType.parseMediaType("application/vnd.mx-excel"))
                .header("Content-Disposition", "attachment;filename=" + filename).body(body);
    }

}
