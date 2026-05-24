package com.example.intel.common.dto.source;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SourcePageDTO {
    /**
     * 主键ID
     */
    private Long id;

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
     * 状态 1有效 0无效
     */
    private Integer status;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

    /**
     * 来源类型 (翻译)
     */
    private String sourceTypeName;

    /**
     * 状态(翻译)
     */
    private String statusName;
}
