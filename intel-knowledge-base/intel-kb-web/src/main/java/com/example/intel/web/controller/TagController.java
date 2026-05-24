package com.example.intel.web.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.tag.*;
import com.example.intel.common.result.Result;
import com.example.intel.dao.entity.IntelTag;
import com.example.intel.service.TagService;
import com.example.intel.web.util.FileDownloadUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 标签管理
 */
@RestController
@RequestMapping("/tag")
public class TagController {
    @Autowired
    private TagService tagService;

    /**
     * 新增
     *
     * @param intelTag
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody IntelTag intelTag) {
        tagService.add(intelTag);
        return Result.success("新增成功");
    }

    /**
     * 修改
     *
     * @param intelTag
     * @return
     */
    @PutMapping("/update")
    public Result update(@RequestBody IntelTag intelTag) {
        tagService.update(intelTag);
        return Result.success("修改成功");
    }

    /**
     * 删除
     *
     * @param id
     * @return
     */
    @DeleteMapping("/delete")
    public Result delete(@RequestParam("id") Long id) {
        tagService.delete(id);
        return Result.success("删除成功");
    }

    /**
     * 分页列表
     *
     * @param dto
     * @return
     */
    @PostMapping("/page")
    public Result page(@RequestBody TagPageSearchDTO dto) {
        Page<TagPageDTO> page = tagService.page(dto);
        return Result.success(page);
    }

    /**
     * 今日新增数量
     *
     * @return
     */
    @GetMapping("/getTodayAddedCount")
    public Result getTodayAddedCount() {
        Integer todayAddedCount = tagService.getTodayAddedCount();
        return Result.success(todayAddedCount);
    }

    /**
     * 详情
     *
     * @param id
     * @return
     */
    @GetMapping("/detail")
    public Result detail(@RequestParam("id") Long id) {
        IntelTagDTO ret = tagService.getDetail(id);
        return Result.success(ret);
    }

    /**
     * 下载
     *
     * @param queryDTO
     * @param response
     */
    @PostMapping("/export")
    public void export(@RequestBody TagPageSearchDTO queryDTO, HttpServletResponse response) {
        byte[] bytes = tagService.exportExcelBytes(queryDTO);

        FileDownloadUtil.downloadBytes(
                response,
                bytes,
                "标签信息.xlsx",
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        );
    }

    /**
     * 批量删除
     *
     * @param params
     * @return
     */
    @PostMapping("/batchDelete")
    public Result batchDelete(@RequestBody TagBatchDeleteParamDTO params) {
        tagService.batchDelete(params.getIds());
        return Result.success("删除成功");
    }

    /**
     * 获取标签（分组）
     * @return
     */
    @GetMapping("/getGroupTags")
    public Result<List<GroupTagDTO>> getGroupTags(){
        return Result.success(tagService.getGroupTags());
    }

}
