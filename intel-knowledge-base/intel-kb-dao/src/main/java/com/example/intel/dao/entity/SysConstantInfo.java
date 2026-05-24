package com.example.intel.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 系统常量信息表
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("sys_constant_info")
public class SysConstantInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 常量分类编码，如 intel_status、source_type
     */
    private String constType;

    /**
     * 常量分类名称
     */
    private String constTypeName;

    /**
     * 常量项编码
     */
    private String constCode;

    /**
     * 常量项名称
     */
    private String constName;

    /**
     * 常量项值
     */
    private String constValue;

    /**
     * 排序号，越小越靠前
     */
    private Integer sortNo;

    /**
     * 状态：1启用，0停用
     */
    private Integer status;

    /**
     * 是否系统内置：1是，0否
     */
    private Integer systemFlag;

    /**
     * 展示颜色，可用于前端标签色
     */
    private String color;

    /**
     * 扩展信息JSON
     */
    private String extJson;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人ID
     */
    private Long createUserId;

    /**
     * 创建人姓名
     */
    private String createUserName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人ID
     */
    private Long updateUserId;

    /**
     * 修改人姓名
     */
    private String updateUserName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 逻辑删除：0否，1是
     */
    private Integer deleted;
}