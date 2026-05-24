package com.example.intel.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 情报标签关联表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("intel_info_tag_rel")
public class IntelInfoTagRel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 情报ID
     */
    private Long intelId;

    /**
     * 标签ID
     */
    private Long tagId;

    /**
     * 标签来源 manual/ai/rule
     */
    private String tagSource;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
