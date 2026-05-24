package com.example.intel.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.info.IntelInfoDTO;
import com.example.intel.common.dto.info.IntelInfoPageDTO;
import com.example.intel.common.dto.info.IntelInfoPageSearchDTO;
import com.example.intel.dao.entity.IntelInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IntelInfoMapper extends BaseMapper<IntelInfo> {
    /**
     * 分页列表
     *
     * @param page
     * @param dto
     * @return
     */
    Page<IntelInfoPageDTO> getPage(Page<IntelInfoPageDTO> page, @Param("dto") IntelInfoPageSearchDTO dto);

    Integer getTodayAddedCount();

    IntelInfoDTO getDetail(@Param("id") Long id);

    List<IntelInfoDTO> queryPage(@Param("offset") int offset, @Param("pageSize") int pageSize);

    void updateEsStatus(@Param("list") List<IntelInfoDTO> list, @Param("statusSuccess") String statusSuccess);

    List<IntelInfoDTO> getListByIds(@Param("ids") List<Long> ids);
}
