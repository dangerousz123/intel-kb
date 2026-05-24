package com.example.intel.common.dto.info;

import com.example.intel.common.dto.PageDTO;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Accessors(chain = true)
public class IntelInfoPageSearchDTO extends PageDTO {
    /**
     * 标题
     */
    private String title;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 来源ID
     */
    private Long sourceId;

    /**
     * 发布时间
     */
    private LocalDateTime publishStartTime;

    private LocalDateTime publishEndTime;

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
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 标签集合
     */
    private List<String> tagList;
}
