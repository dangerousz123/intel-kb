package com.example.intel.es.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * ES文档对象
 */
@Data
@Accessors(chain = true)
public class IntelEsDocDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 业务编号
     */
    private String intelId;

    /**
     * 标题
     */
    private String title;

    /**
     * 摘要
     */
    private String summary;

    /**
     * 正文内容
     */
    private String zwnr;

    /**
     * 来源ID
     */
    private String sourceId;

    private String sourceName;

    /**
     * 作者
     */
    private String author;

    /**
     * 地区
     */
    private String region;

    /**
     * 发布时间
     */
    private LocalDateTime publishTime;

    /**
     * 状态
     */
    private String status;

    /**
     * 标签ID集合
     */
    private List<Long> tagIds;
    private List<String> tagNames;
}