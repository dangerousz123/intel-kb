package com.example.intel.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.info.IntelInfoDTO;
import com.example.intel.common.dto.info.IntelInfoPageDTO;
import com.example.intel.common.dto.info.IntelInfoPageSearchDTO;
import com.example.intel.dao.entity.IntelInfo;

import java.util.List;

public interface IntelInfoService {
    void add(IntelInfoDTO dto);

    void update(IntelInfoDTO dto);

    void delete(Long id);

    Page<IntelInfoPageDTO> page(IntelInfoPageSearchDTO infoPageSearchDTO);

    Integer getTodayAddedCount();

    IntelInfoDTO getDetail(Long id);

    void pushAll();

    void pushToEs(List<Long> ids);
}
