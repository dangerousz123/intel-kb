package com.example.intel.web.controller;

import com.example.intel.common.dto.file.FileDownloadDTO;
import com.example.intel.common.dto.file.UploadFileVO;
import com.example.intel.common.result.Result;
import com.example.intel.service.FileService;
import com.example.intel.web.util.FileDownloadUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/file")
public class FileController {
    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public Result<UploadFileVO> upload(@RequestParam("file") MultipartFile file,
                                       @RequestParam("tableName") String tableName,
                                       @RequestParam("fjbs") String fjbs) throws IOException {
        return Result.success(fileService.upload(file.getOriginalFilename(), file.getInputStream(), file.getSize(), tableName, fjbs));
    }

    @GetMapping("/download")
    public void download(@RequestParam("id") Long id, HttpServletResponse response) {
        FileDownloadDTO fileDownloadDTO = fileService.getDownloadFile(id);
        FileDownloadUtil.downloadFile(
                response,
                new File(fileDownloadDTO.getFullFilePath()),
                fileDownloadDTO.getFileName()
        );
    }
}
