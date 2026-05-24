package com.example.intel.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.constant.ExportColumn;
import com.example.intel.common.dto.source.IntelSourceDTO;
import com.example.intel.common.dto.source.SourceExportVO;
import com.example.intel.common.dto.source.SourcePageDTO;
import com.example.intel.common.dto.source.SourcePageSearchDTO;
import com.example.intel.common.exception.BusinessException;
import com.example.intel.common.utils.DateTimeUtil;
import com.example.intel.common.utils.ExcelExportUtil;
import com.example.intel.dao.entity.IntelSource;
import com.example.intel.dao.mapper.IntelSourceMapper;
import com.example.intel.service.SourceService;
import org.apache.poi.ss.usermodel.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class SourceServiceImpl implements SourceService {
    @Autowired
    private IntelSourceMapper intelSourceMapper;

    /**
     * 新增
     *
     * @param intelSource
     * @return
     */
    @Override
    public void add(IntelSource intelSource) {
        // 校验参数
        this.validateIntelSource(intelSource);

        IntelSource exist = intelSourceMapper.selectBySourceCode(intelSource.getSourceCode());
        if (exist != null) {
            throw new BusinessException("来源编码已存在");
        }

        int inserted = intelSourceMapper.insert(intelSource);
        if (inserted <= 0) {
            throw new BusinessException("新增失败");
        }
    }

    /**
     * 修改
     *
     * @param intelSource
     */
    @Override
    public void update(IntelSource intelSource) {
        //校验参数
        this.validateIntelSource(intelSource);

        if (intelSource.getId() == null) {
            throw new BusinessException("来源ID不能为空");
        }

        IntelSource exist = intelSourceMapper.selectBySourceCode(intelSource.getSourceCode());
        if (exist != null && !exist.getId().equals(intelSource.getId())) {
            throw new BusinessException("来源编码已存在");
        }

        int updated = intelSourceMapper.updateById(intelSource);
        if (updated <= 0) {
            throw new BusinessException("修改失败");
        }
    }

    /**
     * 删除
     *
     * @param id
     */
    @Override
    public void delete(Long id) {
        if (null == id){
            throw new BusinessException("记录ID 不能为空");
        }

        IntelSource source = intelSourceMapper.selectById(id);
        if (source == null) {
            throw new BusinessException("记录不存在");
        }

        int deleted = intelSourceMapper.deleteById(id);
        if (deleted <= 0) {
            throw new BusinessException("删除失败");
        }
    }

    /**
     * 校验
     *
     * @param intelSource
     */
    private void validateIntelSource(IntelSource intelSource) {
        if (intelSource == null) {
            throw new BusinessException("来源数据不能为空");
        }
        if (!StringUtils.hasText(intelSource.getSourceCode())) {
            throw new BusinessException("来源编码不能为空");
        }
        if (!StringUtils.hasText(intelSource.getSourceName())) {
            throw new BusinessException("来源名称不能为空");
        }
    }

    /**
     * 获取列表
     *
     * @param dto
     * @return
     */
    @Override
    public Page<SourcePageDTO> getPage(SourcePageSearchDTO dto) {
        Page<SourcePageDTO> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        return intelSourceMapper.getPage(page, dto);
    }

    /**
     * 今日新增数量
     *
     * @return
     */
    @Override
    public Integer getTodayAddedCount() {
        return intelSourceMapper.getTodayAddedCount();
    }

    @Override
    public IntelSourceDTO getDetail(Long id) {
        IntelSourceDTO ret = intelSourceMapper.getDetail(id);
        // 最近使用时间 关联情报数
        return ret;
    }

    @Override
    public byte[] exportExcelBytes(SourcePageSearchDTO queryDTO) {
        List<SourcePageDTO> list = intelSourceMapper.selectExportList(queryDTO);

        List<SourceExportVO> exportList = list.stream().map(item -> {
            SourceExportVO vo = new SourceExportVO();
            vo.setSourceCode(item.getSourceCode());
            vo.setSourceName(item.getSourceName());
            vo.setSourceType(item.getSourceTypeName());
            vo.setSourceUrl(item.getSourceUrl());
            vo.setStatusName(item.getStatusName());
            vo.setRemark(item.getRemark());
            vo.setCreateTime(DateTimeUtil.format(item.getCreateTime(),DateTimeUtil.PATTERN_DATE_TIME));
            vo.setUpdateTime(DateTimeUtil.format(item.getUpdateTime(),DateTimeUtil.PATTERN_DATE_TIME));
            return vo;
        }).toList();

        List<ExportColumn<SourceExportVO>> columns = List.of(
                new ExportColumn<>("来源编码", 15, SourceExportVO::getSourceCode),
                new ExportColumn<>("来源名称", 25, SourceExportVO::getSourceName),
                new ExportColumn<>("来源类型", 18, SourceExportVO::getSourceType),
                new ExportColumn<>("来源地址", 40, SourceExportVO::getSourceUrl),
                new ExportColumn<>("状态", 12, SourceExportVO::getStatusName),
                new ExportColumn<>("备注", 30, SourceExportVO::getRemark),
                new ExportColumn<>("创建时间", 22, SourceExportVO::getCreateTime),
                new ExportColumn<>("更新时间", 22, SourceExportVO::getUpdateTime)
        );

        return ExcelExportUtil.export("来源信息", columns, exportList);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void batchDelete(List<Long> ids) {
        if (CollectionUtils.isEmpty(ids)){
            throw new BusinessException("未选中需要删除的数据");
        }
        intelSourceMapper.deleteBatchIds(ids);
    }
}
