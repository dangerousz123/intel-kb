package com.example.intel.web.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.info.IntelInfoDTO;
import com.example.intel.common.dto.info.IntelInfoPageDTO;
import com.example.intel.common.dto.info.IntelInfoPageSearchDTO;
import com.example.intel.common.result.Result;
import com.example.intel.dao.entity.IntelInfo;
import com.example.intel.service.IntelInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 情报CRUD
 */
@RestController
@RequestMapping("/intel")
public class IntelController {
    @Autowired
    private IntelInfoService intelInfoService;

    /**
     * 新增
     * @param dto
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody IntelInfoDTO dto){
        intelInfoService.add(dto);
        return Result.success("新增成功");
    }

    /**
     * 修改
     * @param dto
     * @return
     */
    @PutMapping("/update")
    public Result update(@RequestBody IntelInfoDTO dto){
        intelInfoService.update(dto);
        return Result.success("修改成功");
    }

    /**
     * 删除
     * @param id
     * @return
     */
    @DeleteMapping("/delete")
    public Result delete(@RequestParam("id") Long id){
        intelInfoService.delete(id);
        return Result.success("删除成功");
    }

    /**
     * 分页列表
     * @param infoPageSearchDTO
     * @return
     */
    @PostMapping("/page")
    public Result page(@RequestBody IntelInfoPageSearchDTO infoPageSearchDTO){
        Page<IntelInfoPageDTO> page = intelInfoService.page(infoPageSearchDTO);
        return Result.success(page);
    }

    /**
     * 今日新增数量
     * @return
     */
    @GetMapping("/getTodayAddedCount")
    public Result getTodayAddedCount(){
        Integer todayAddedCount = intelInfoService.getTodayAddedCount();
        return Result.success(todayAddedCount);
    }

    /**
     * 详情
     * @param id
     * @return
     */
    @GetMapping("/detail")
    public Result detail(@RequestParam("id") Long id){
        IntelInfoDTO ret = intelInfoService.getDetail(id);
        return Result.success(ret);
    }

    /**
     * 推送ES
     * @return
     */
    @GetMapping("/pushAll")
    public Result pushAll(){
        intelInfoService.pushAll();
        return Result.success();
    }

    /**
     * 推送ES
     * @param ids
     * @return
     */
    @PostMapping("/pushToEs")
    public Result pushToEs(@RequestBody List<Long> ids){
        intelInfoService.pushToEs(ids);
        return Result.success();
    }

    @GetMapping("/test")
    public Map<String, Object> test(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> map = new HashMap<>();
        map.put("message", "访问成功");
        map.put("sub", jwt.getSubject());
        map.put("preferred_username", jwt.getClaimAsString("preferred_username"));
        map.put("email", jwt.getClaimAsString("email"));
        map.put("scope", jwt.getClaimAsString("scope"));
        map.put("realm_access", jwt.getClaim("realm_access"));
        map.put("resource_access", jwt.getClaim("resource_access"));
        map.put("claims", jwt.getClaims());
        return map;
    }
}
