package com.example.intel.service;

import com.example.intel.common.dto.constant.SysConstantInfoDTO;

import java.util.List;
import java.util.Map;

public interface ConstantService {
    /**
     * 获取常量信息
     * @param constType
     * @return
     */
    List<SysConstantInfoDTO> getConstant(String constType);

    /**
     * 批量获取常量信息
     * @param list
     * @return
     */
    Map<String, List<SysConstantInfoDTO>> getConstants(List<String> list);
}
