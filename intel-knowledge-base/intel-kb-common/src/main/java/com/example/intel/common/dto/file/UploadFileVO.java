package com.example.intel.common.dto.file;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 返回前端-对象
 */
@Data
@Accessors(chain = true)
public class UploadFileVO {
    private Long id;
    private String fjbs;
    private String fileName;
    private String fileNewName;
    private String filePath;
    private Long fileSize;
}
