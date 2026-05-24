package com.example.intel.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.source.IntelSourceDTO;
import com.example.intel.common.dto.source.SourcePageDTO;
import com.example.intel.common.dto.source.SourcePageSearchDTO;
import com.example.intel.dao.entity.IntelSource;

import java.util.List;

public interface SourceService {
    /**
     * 新增
     * @param intelSource
     * @return
     */
    void add(IntelSource intelSource);

    /**
     * 获取列表
     * @param dto
     * @return
     */
    Page<SourcePageDTO> getPage(SourcePageSearchDTO dto);

    /**
     * 修改
     * @param intelSource
     */
    void update(IntelSource intelSource);

    /**
     * 删除
     * @param id
     */
    void delete(Long id);

    /**
     * 今日新增数量
     * @return
     */
    Integer getTodayAddedCount();

    /**
     * 详情
     * @param id
     * @return
     */
    IntelSourceDTO getDetail(Long id);

    byte[] exportExcelBytes(SourcePageSearchDTO queryDTO);

    void batchDelete(List<Long> ids);
}
