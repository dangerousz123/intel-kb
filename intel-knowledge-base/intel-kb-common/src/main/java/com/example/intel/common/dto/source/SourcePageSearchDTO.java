package com.example.intel.common.dto.source;

import com.example.intel.common.dto.PageDTO;
import lombok.Data;

@Data
public class SourcePageSearchDTO extends PageDTO {
    /**
     * 来源编码
     */
    private String sourceCode;
    /**
     * 来源名称
     */
    private String sourceName;
    /**
     * 来源类型
     */
    private String sourceType;
    /**
     * 来源地址
     */
    private String sourceUrl;
    /**
     * 状态
     */
    private String status;
}
