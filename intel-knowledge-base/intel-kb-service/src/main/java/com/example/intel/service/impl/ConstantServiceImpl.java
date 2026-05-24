package com.example.intel.service.impl;

import com.example.intel.common.dto.constant.SysConstantInfoDTO;
import com.example.intel.dao.mapper.SysConstantInfoMapper;
import com.example.intel.service.ConstantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ConstantServiceImpl implements ConstantService {
    @Autowired
    private SysConstantInfoMapper sysConstantInfoMapper;
    private static final String STATUS = "1";

    /**
     * 获取常量信息
     *
     * @param constType
     * @return
     */
    @Override
    public List<SysConstantInfoDTO> getConstant(String constType) {
        return this.getConstant(constType, STATUS);
    }

    /**
     * 批量获取常量信息
     *
     * @param list
     * @return
     */
    @Override
    public Map<String, List<SysConstantInfoDTO>> getConstants(List<String> list) {
        return this.getConstants(list,STATUS);
    }

    private List<SysConstantInfoDTO> getConstant(String constType, String status){
        return sysConstantInfoMapper.getConstant(constType, status);
    }

    private Map<String, List<SysConstantInfoDTO>> getConstants(List<String> list, String status) {
        List<SysConstantInfoDTO> infoDTOList = sysConstantInfoMapper.getConstants(list,status);
        Map<String, List<SysConstantInfoDTO>> collect = infoDTOList.stream()
                .collect(Collectors.groupingBy(
                        SysConstantInfoDTO::getConstType,
                        Collectors.toList()
                ));
        return collect;
    }
}
