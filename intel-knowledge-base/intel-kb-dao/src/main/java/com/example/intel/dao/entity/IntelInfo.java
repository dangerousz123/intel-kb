package com.example.intel.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
@TableName("intel_info")
public class IntelInfo {

    @TableId(type = IdType.AUTO)
    private Long id;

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
     * 正文 xt_fjys.fjbs
     */
    private String zw;

    /**
     * 来源ID
     */
    private String sourceId;

    /**
     * 发布时间
     */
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
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;


}
