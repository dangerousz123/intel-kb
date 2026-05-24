package com.example.intel.common.dto.source;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class SourceExportVO {
    private String sourceCode;
    private String sourceName;
    private String sourceType;
    private String sourceUrl;
    private String statusName;
    private String remark;
    private String createTime;
    private String updateTime;
}
