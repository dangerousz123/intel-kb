package com.example.intel.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.intel.common.dto.constant.SysConstantInfoDTO;
import com.example.intel.dao.entity.SysConstantInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysConstantInfoMapper extends BaseMapper<SysConstantInfo> {

    List<SysConstantInfoDTO> getConstant(@Param("constType") String constType, @Param("status") String status);

    List<SysConstantInfoDTO> getConstants(@Param("list") List<String> list, @Param("status") String status);
}
