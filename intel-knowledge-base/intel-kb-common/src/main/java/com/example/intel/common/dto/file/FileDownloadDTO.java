package com.example.intel.common.dto.file;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class FileDownloadDTO {
    private String fileName;
    private String fullFilePath;
}
