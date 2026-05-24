package com.example.intel.web.controller;

import com.example.intel.common.dto.constant.SysConstantInfoDTO;
import com.example.intel.common.result.Result;
import com.example.intel.service.ConstantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 常量信息
 */
@RestController
@RequestMapping("/constant")
public class ConstantController {
    @Autowired
    private ConstantService constantService;


    /**
     * 获取常量信息
     * @param constType
     * @return
     */
    @GetMapping("/getConstant")
    public Result getConstant(@RequestParam("constType") String constType){
        List<SysConstantInfoDTO> rets = constantService.getConstant(constType);
        return Result.success(rets);
    }

    /**
     * 批量获取常量信息
     * @param list
     * @return
     */
    @PostMapping("/getConstants")
    public Result getConstants(@RequestBody List<String> list){
        Map<String,List<SysConstantInfoDTO>> rets = constantService.getConstants(list);
        return Result.success(rets);
    }


}
