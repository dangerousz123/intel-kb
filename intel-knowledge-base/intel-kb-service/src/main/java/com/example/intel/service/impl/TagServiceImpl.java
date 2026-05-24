package com.example.intel.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.constant.ExportColumn;
import com.example.intel.common.dto.tag.GroupTagDTO;
import com.example.intel.common.dto.tag.IntelTagDTO;
import com.example.intel.common.dto.tag.TagPageDTO;
import com.example.intel.common.dto.tag.TagPageSearchDTO;
import com.example.intel.common.exception.BusinessException;
import com.example.intel.common.utils.DateTimeUtil;
import com.example.intel.common.utils.ExcelExportUtil;
import com.example.intel.dao.entity.IntelTag;
import com.example.intel.dao.mapper.IntelTagMapper;
import com.example.intel.service.TagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class TagServiceImpl implements TagService {
    @Autowired
    private IntelTagMapper intelTagMapper;

    @Override
    public void add(IntelTag intelTag) {
        // 校验参数
        this.validateTagSource(intelTag);

        IntelTag exist = intelTagMapper.selectByTagCode(intelTag.getTagCode());
        if (exist != null) {
            throw new BusinessException("标签编码已存在");
        }

        int inserted = intelTagMapper.insert(intelTag);
        if (inserted <= 0) {
            throw new BusinessException("新增失败");
        }
    }

    /**
     * 校验
     *
     * @param intelTag
     */
    private void validateTagSource(IntelTag intelTag) {
        if (intelTag == null) {
            throw new BusinessException("标签数据不能为空");
        }
        if (!StringUtils.hasText(intelTag.getTagCode())) {
            throw new BusinessException("标签编码不能为空");
        }
        if (!StringUtils.hasText(intelTag.getTagName())) {
            throw new BusinessException("标签名称不能为空");
        }
    }

    @Override
    public void update(IntelTag intelTag) {
        // 校验参数
        this.validateTagSource(intelTag);

        if (intelTag.getId() == null) {
            throw new BusinessException("标签ID不能为空");
        }

        IntelTag exist = intelTagMapper.selectByTagCode(intelTag.getTagCode());
        if (exist != null && !exist.getId().equals(intelTag.getId())) {
            throw new BusinessException("标签编码已存在");
        }

        int updated = intelTagMapper.updateById(intelTag);
        if (updated <= 0) {
            throw new BusinessException("修改失败");
        }
    }

    @Override
    public void delete(Long id) {
        if (null == id) {
            throw new BusinessException("记录ID 不能为空");
        }

        IntelTag intelTag = intelTagMapper.selectById(id);
        if (intelTag == null) {
            throw new BusinessException("记录不存在");
        }

        int deleted = intelTagMapper.deleteById(id);
        if (deleted <= 0) {
            throw new BusinessException("删除失败");
        }
    }

    @Override
    public Page<TagPageDTO> page(TagPageSearchDTO dto) {
        Page<TagPageDTO> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        return intelTagMapper.getPage(page, dto);
    }

    @Override
    public Integer getTodayAddedCount() {
        return intelTagMapper.getTodayAddedCount();
    }

    @Override
    public IntelTagDTO getDetail(Long id) {
        IntelTagDTO ret = intelTagMapper.getDetail(id);
        // 最近使用时间 关联情报数
        return ret;
    }

    @Override
    public byte[] exportExcelBytes(TagPageSearchDTO queryDTO) {
        List<TagPageDTO> list = intelTagMapper.selectExportList(queryDTO);
        List<ExportColumn<TagPageDTO>> columns = List.of(
                new ExportColumn<>("标签编码", 25, TagPageDTO::getTagCode),
                new ExportColumn<>("标签名称", 25, TagPageDTO::getTagName),
                new ExportColumn<>("标签类型", 18, TagPageDTO::getTagTypeName),
                new ExportColumn<>("状态", 12, TagPageDTO::getStatusName),
                new ExportColumn<>("备注", 30, TagPageDTO::getRemark),
                new ExportColumn<>("创建时间", 22, (item) -> DateTimeUtil.format(item.getCreateTime(), DateTimeUtil.PATTERN_DATE_TIME)),
                new ExportColumn<>("更新时间", 22, (item) -> DateTimeUtil.format(item.getUpdateTime(), DateTimeUtil.PATTERN_DATE_TIME))
        );

        return ExcelExportUtil.export("标签信息", columns, list);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void batchDelete(List<Long> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            throw new BusinessException("未选中需要删除的数据");
        }
        intelTagMapper.deleteBatchIds(ids);
    }

    @Override
    public List<GroupTagDTO> getGroupTags() {
        Page<TagPageDTO> page = new Page<>(1, 99999);
        Page<TagPageDTO> tagMapperPage = intelTagMapper.getPage(page, null);
        if (tagMapperPage == null) {
            throw new BusinessException("未创建标签,请到\"来源标签管理》标签管理》新增\" ");
        }
        List<GroupTagDTO> groupTagDTOList = tagMapperPage.getRecords().stream()
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(
                        TagPageDTO::getTagType,
                        LinkedHashMap::new,
                        Collectors.toList()
                ))
                .values()
                .stream()
                .map(this::buildGroupTagDTO)
                .collect(Collectors.toList());

        return groupTagDTOList;
    }

    /**
     * 构建标签组
     * @param groupList
     * @return
     */
    private GroupTagDTO buildGroupTagDTO(List<TagPageDTO> groupList) {
        TagPageDTO first = groupList.get(0);

        GroupTagDTO groupTagDTO = new GroupTagDTO();
        groupTagDTO.setTag(first.getTagType())
                .setTagName(first.getTagTypeName())
                .setSingleSelect(false)
                .setChildren(groupList.stream()
                        .map(this::buildChildrenDTO)
                        .collect(Collectors.toList()));

        return groupTagDTO;
    }

    /**
     * 构建子标签
     * @param tagPageDTO
     * @return
     */
    private GroupTagDTO.ChildrenDTO buildChildrenDTO(TagPageDTO tagPageDTO) {
        GroupTagDTO.ChildrenDTO childrenDTO = new GroupTagDTO.ChildrenDTO();
        childrenDTO.setId(tagPageDTO.getId())
                .setTagName(tagPageDTO.getTagName());
        return childrenDTO;
    }
}
