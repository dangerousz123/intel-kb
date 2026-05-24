package com.example.intel.service;

import com.example.intel.common.dto.file.FileDownloadDTO;
import com.example.intel.common.dto.file.UploadFileVO;

import java.io.InputStream;
import java.util.List;

public interface FileService {

    UploadFileVO upload(String originalFilename, InputStream inputStream, long size, String tableName, String fjbs);

    void updateAttachmentStatusToFormal(List<String> attachmentIdList, String fjbs);

    List<UploadFileVO> getFileList(String fjbs);

    FileDownloadDTO getDownloadFile(Long id);
}
