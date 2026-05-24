package com.example.intel.common.dto.info;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Accessors(chain = true)
public class IntelInfoPageDTO {
    private Long id;

    /**
     * 情报编号
     */
    private String intelNo;

    /**
     * 标题
     */
    private String title;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 正文 xt_fjys.fjbs
     */
    private String zw;

    /**
     * 来源ID
     */
    private String sourceId;
    private String sourceName;

    /**
     * 发布时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private LocalDateTime publishTime;

    /**
     * 作者
     */
    private String author;

    /**
     * 地区
     */
    private String region;

    /**
     * 语言
     */
    private String language;

    /**
     * 状态 1有效 0无效
     */
    private String status;

    /**
     * 是否已分段 0否 1是
     */
    private String segmentStatus;

    /**
     * 是否已向量化 0否 1是 2进行中
     */
    private String vectorStatus;

    /**
     * 删除标志 0未删 1已删
     */
    private String deleteFlag;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    private String tagNames;

    private List<String> tagNameList;

    private String esStatus;

    private String esStatusName;
}
