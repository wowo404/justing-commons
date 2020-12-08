package org.justing.commons.web.controller;

import org.justing.commons.model.FileResp;
import org.justing.commons.model.Response;
import org.justing.commons.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.util.List;

/**
 * 文件上传下载controller
 *
 * @author liuzhangsheng
 * @create 2019/3/31
 */
@RequestMapping("file")
@RestController
public class FileController {

    @Autowired
    private FileService fileService;

    /**
     * 多文件上传
     * input的name是同一个
     * @param files
     * @return
     */
    @PostMapping("upload")
    public Response<List<FileResp>> upload(@RequestParam("file") List<MultipartFile> files){
        return Response.ok(fileService.upload(files));
    }

    /**
     * 多文件上传
     * input的name是不同的
     * @param files
     * @return
     */
    @PostMapping("uploadDifferent")
    public Response<List<FileResp>> upload(@RequestParam("file") List<MultipartFile> files, @RequestParam("image") List<MultipartFile> images){
        files.addAll(images);
        return Response.ok(fileService.upload(files));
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
