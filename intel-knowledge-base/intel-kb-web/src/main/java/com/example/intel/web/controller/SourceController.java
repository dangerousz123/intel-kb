package com.example.intel.web.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.source.IntelSourceDTO;
import com.example.intel.common.dto.source.SourceBatchDeleteParam;
import com.example.intel.common.dto.source.SourcePageDTO;
import com.example.intel.common.dto.source.SourcePageSearchDTO;
import com.example.intel.common.result.Result;
import com.example.intel.dao.entity.IntelSource;
import com.example.intel.service.SourceService;
import com.example.intel.web.util.FileDownloadUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 情报来源
 */
@RestController
@RequestMapping("/source")
public class SourceController {
    @Autowired
    private SourceService sourceService;

    /**
     * 新增
     * @param intelSource
     * @return
     */
    @PostMapping("/add")
    public Result<?> add(@RequestBody IntelSource intelSource){
        sourceService.add(intelSource);
        return Result.success("新增成功");
    }

    /**
     * 修改
     * @param intelSource
     * @return
     */
    @PutMapping("/update")
    public Result update(@RequestBody IntelSource intelSource){
        sourceService.update(intelSource);
        return Result.success("修改成功");
    }

    /**
     * 删除
     * @param id
     * @return
     */
    @DeleteMapping("/delete")
    public Result delete(@RequestParam("id") Long id){
        sourceService.delete(id);
        return Result.success("删除成功");
    }

    @PostMapping("/page")
    public Result<?> page(@RequestBody SourcePageSearchDTO dto) {
        // dto 包含 pageNum、pageSize 和查询条件
        Page<SourcePageDTO> page = sourceService.getPage(dto);
        return Result.success(page);
    }

    /**
     * 今日新增数量
     * @return
     */
    @GetMapping("/getTodayAddedCount")
    public Result getTodayAddedCount(){
        Integer todayAddedCount = sourceService.getTodayAddedCount();
        return Result.success(todayAddedCount);
    }

    /**
     * 详情
     * @param id
     * @return
     */
    @GetMapping("/detail")
    public Result detail(@RequestParam("id") Long id){
        IntelSourceDTO ret = sourceService.getDetail(id);
        return Result.success(ret);
    }

    /**
     * 下载
     * @param queryDTO
     * @param response
     */
    @PostMapping("/export")
    public void export(@RequestBody SourcePageSearchDTO queryDTO, HttpServletResponse response) {
        byte[] bytes = sourceService.exportExcelBytes(queryDTO);

        FileDownloadUtil.downloadBytes(
                response,
                bytes,
                "来源信息.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        );
    }

    /**
     * 批量删除
     * @param params
     * @return
     */
    @PostMapping("/batchDelete")
    public Result batchDelete(@RequestBody SourceBatchDeleteParam params){
        sourceService.batchDelete(params.getIds());
        return Result.success("删除成功");
    }

}
