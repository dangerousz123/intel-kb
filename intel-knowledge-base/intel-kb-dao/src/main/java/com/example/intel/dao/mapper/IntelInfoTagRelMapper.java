package com.example.intel.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.intel.dao.entity.IntelInfoTagRel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IntelInfoTagRelMapper extends BaseMapper<IntelInfoTagRel> {
    List<Long> getTagRel(@Param("id") Long id);

    void deleteByIntelId(@Param("id") Long id);
}
