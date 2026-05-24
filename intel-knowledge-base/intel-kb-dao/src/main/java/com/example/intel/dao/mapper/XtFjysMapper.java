package com.example.intel.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.intel.dao.entity.XtFjys;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface XtFjysMapper extends BaseMapper<XtFjys> {
    void updateAttachmentStatusToFormal(@Param("attachmentIdList") List<String> attachmentIdList, @Param("fjbs") String fjbs);

    List<XtFjys> selectByfjbs(@Param("fjbs") String fjbs);

    void updateAttachmentStatusToInvalid(@Param("attachmentIdList") List<String> attachmentIdList, @Param("fjbs") String fjbs);
}
