package com.example.intel.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.source.IntelSourceDTO;
import com.example.intel.common.dto.source.SourcePageDTO;
import com.example.intel.common.dto.source.SourcePageSearchDTO;
import com.example.intel.dao.entity.IntelSource;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 情报来源 Mapper
 */
@Mapper
public interface IntelSourceMapper extends BaseMapper<IntelSource> {

    Page<SourcePageDTO> getPage(Page<SourcePageDTO> page, @Param("dto") SourcePageSearchDTO dto);

    IntelSource selectBySourceCode(String sourceCode);

    Integer getTodayAddedCount();

    IntelSourceDTO getDetail(@Param("id") Long id);

    List<SourcePageDTO> selectExportList(@Param("dto") SourcePageSearchDTO queryDTO);
}