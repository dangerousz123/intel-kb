package com.example.intel.dao.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
@TableName("xt_fjys")
public class XtFjys {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 源文件名
     */
    private String fileName;

    /**
     * 文件后缀
     */
    private String fileExt;

    /**
     * 文件大小，单位字节
     */
    private Long fileSize;

    /**
     * 存储相对路径或者完整路径
     */
    private String filePath;

    /**
     * 新文件名
     */
    private String fileNewName;

    /**
     * 上传人ID
     */
    private Long uploadUserId;

    /**
     * 上传人姓名
     */
    private String uploadUserName;

    /**
     * 备注
     */
    private String remark;

    /**
     * 状态 1有效 0无效
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 附件标识
     */
    private String fjbs;

    /**
     * 业务表名
     */
    private String tableName;
}
