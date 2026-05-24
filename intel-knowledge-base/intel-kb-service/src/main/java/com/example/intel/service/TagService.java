package com.example.intel.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.tag.GroupTagDTO;
import com.example.intel.common.dto.tag.IntelTagDTO;
import com.example.intel.common.dto.tag.TagPageDTO;
import com.example.intel.common.dto.tag.TagPageSearchDTO;
import com.example.intel.dao.entity.IntelTag;

import java.util.List;

public interface TagService {
    void add(IntelTag intelTag);

    void update(IntelTag intelTag);

    void delete(Long id);

    Page<TagPageDTO> page(TagPageSearchDTO dto);

    Integer getTodayAddedCount();

    IntelTagDTO getDetail(Long id);

    byte[] exportExcelBytes(TagPageSearchDTO queryDTO);

    void batchDelete(List<Long> ids);

    List<GroupTagDTO> getGroupTags();
}
