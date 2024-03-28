package org.justing.commons.web.controller;

import org.justing.commons.model.FileResp;
import org.justing.commons.model.Response;
import org.justing.commons.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 文件上传下载controller
 * TODO:遗留问题：在operation中引入了此模块，如果Mapping中不写produces，返回的是xml，看日志没有使用MappingToJson，使用的是MappingToXml，why？？
 *
 * @author liuzhangsheng
 * @create 2019/3/31
 */
@RequestMapping("file")
@Controller
public class FileController {

    @Autowired
    private FileService fileService;

    /**
     * 文件上传，上传后不做任何处理
     *
     * @param files
     * @return
     */
    @ResponseBody//在springboot1.x中只使用了RestController无法返回json
    @PostMapping(value = "upload", produces = "application/json")
    public Response<List<FileResp>> upload(@RequestParam("uploadFile") List<MultipartFile> files) {
        return Response.ok(fileService.upload(files, 0));
    }

    /**
     * 图片上传，等比例缩放
     *
     * @param files
     * @return
     */
    @ResponseBody
    @PostMapping(value = "uploadResize", produces = "application/json")
    public Response<List<FileResp>> uploadResize(@RequestParam("uploadFile") List<MultipartFile> files) {
        return Response.ok(fileService.upload(files, 1));
    }

    /**
     * 图片上传，裁剪
     *
     * @param files
     * @return
     */
    @ResponseBody
    @PostMapping(value = "uploadCut", produces = "application/json")
    public Response<List<FileResp>> uploadCut(@RequestParam("uploadFile") List<MultipartFile> files) {
        return Response.ok(fileService.upload(files, 2));
    }

    /**
     * 多文件上传，图片不做任何处理
     * input的name是不同的
     *
     * @param files
     * @return
     */
    @ResponseBody
    @PostMapping(value = "uploadDifferent", produces = "application/json")
    public Response<List<FileResp>> uploadDifferent(@RequestParam("file") List<MultipartFile> files, @RequestParam("image") List<MultipartFile> images) {
        files.addAll(images);
        return Response.ok(fileService.upload(files, 0));
    }

}
