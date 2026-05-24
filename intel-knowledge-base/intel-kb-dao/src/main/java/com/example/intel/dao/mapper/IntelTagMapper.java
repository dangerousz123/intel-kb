package com.example.intel.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.tag.IntelTagDTO;
import com.example.intel.common.dto.tag.TagPageDTO;
import com.example.intel.common.dto.tag.TagPageSearchDTO;
import com.example.intel.dao.entity.IntelTag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IntelTagMapper extends BaseMapper<IntelTag> {
    IntelTag selectByTagCode(@Param("tagCode") String tagCode);

    Page<TagPageDTO> getPage(Page<TagPageDTO> page, @Param("dto") TagPageSearchDTO dto);

    Integer getTodayAddedCount();

    IntelTagDTO getDetail(@Param("id") Long id);

    List<TagPageDTO> selectExportList(@Param("dto") TagPageSearchDTO queryDTO);

}
