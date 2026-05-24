package com.example.intel.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.intel.common.dto.info.IntelInfoDTO;
import com.example.intel.common.dto.info.IntelInfoPageDTO;
import com.example.intel.common.dto.info.IntelInfoPageSearchDTO;
import com.example.intel.common.exception.BusinessException;
import com.example.intel.dao.entity.IntelInfo;
import com.example.intel.dao.entity.IntelInfoTagRel;
import com.example.intel.dao.mapper.IntelInfoMapper;
import com.example.intel.dao.mapper.IntelInfoTagRelMapper;
import com.example.intel.dao.mapper.XtFjysMapper;
import com.example.intel.es.dto.IntelEsConvert;
import com.example.intel.es.dto.IntelEsDocDTO;
import com.example.intel.es.service.EsDocumentService;
import com.example.intel.service.FileService;
import com.example.intel.service.IntelInfoService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class IntelInfoServiceImpl implements IntelInfoService {
    @Autowired
    private IntelInfoMapper intelInfoMapper;
    @Autowired
    private FileService fileService;
    @Autowired
    private IntelInfoTagRelMapper tagRelMapper;
    @Autowired
    private EsDocumentService esDocumentService;
    @Autowired
    private IntelEsConvert intelEsConvert;


    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(IntelInfoDTO dto) {
        // 校验参数
        this.validateInfoSource(dto);
        // 附件转正式数据
        fileService.updateAttachmentStatusToFormal(dto.getFileList(), dto.getZw());

        IntelInfo intelInfo = new IntelInfo();
        BeanUtils.copyProperties(dto, intelInfo);
        intelInfo.setIntelId("intel_info_" + UUID.randomUUID().toString().replace("-", ""));

        int inserted = intelInfoMapper.insert(intelInfo);

        // 标签关联
        this.intelInfoTagRel(intelInfo.getId(), dto.getTagIds());
        if (inserted <= 0) {
            throw new BusinessException("新增失败");
        }
    }

    private void intelInfoTagRel(Long intelId, List<Long> tagIds) {
        if (intelId == null) {
            throw new BusinessException("intelInfoTagRel方法,intelId 不能为空 ");
        }
        if (CollectionUtils.isEmpty(tagIds)) {
            return;
        }
        tagIds.forEach(tagId -> {
            IntelInfoTagRel intelInfoTagRel = new IntelInfoTagRel();
            intelInfoTagRel.setIntelId(intelId)
                    .setTagId(tagId)
                    .setCreateTime(LocalDateTime.now());
            int inserted = tagRelMapper.insert(intelInfoTagRel);
            if (inserted <= 0) {
                throw new BusinessException("新增关联标签失败");
            }
        });
    }

    /**
     * 校验参数
     *
     * @param dto
     */
    private void validateInfoSource(IntelInfoDTO dto) {
        if (dto == null) {
            throw new BusinessException("情报数据不能为空");
        }
        if (!StringUtils.hasText(dto.getTitle())) {
            throw new BusinessException("情报标题不能为空");
        }
        if (!StringUtils.hasText(dto.getSourceId())) {
            throw new BusinessException("来源不能为空");
        }
        if (dto.getPublishTime() == null) {
            throw new BusinessException("发布时间不能为空");
        }
        if (!StringUtils.hasText(dto.getZw())) {
            throw new BusinessException("正文未上传");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(IntelInfoDTO dto) {
        // 校验参数
        this.validateInfoSource(dto);
        IntelInfo intelInfo = new IntelInfo();
        BeanUtils.copyProperties(dto, intelInfo);
        if (dto.getId() == null) {
            throw new BusinessException("情报ID不能为空");
        }

        int updated = intelInfoMapper.updateById(intelInfo);
        if (updated <= 0) {
            throw new BusinessException("修改失败");
        }
        // 附件处理
        fileService.updateAttachmentStatusToFormal(dto.getFileList(), dto.getZw());

    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new BusinessException("记录ID 不能为空");
        }

        IntelInfo intelInfo = intelInfoMapper.selectById(id);
        if (intelInfo == null) {
            throw new BusinessException("记录不存在");
        }

        int deleted = intelInfoMapper.deleteById(id);
        tagRelMapper.deleteByIntelId(id);
        if (deleted <= 0) {
            throw new BusinessException("删除失败");
        }
    }

    @Override
    public Page<IntelInfoPageDTO> page(IntelInfoPageSearchDTO dto) {
        Page<IntelInfoPageDTO> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        Page<IntelInfoPageDTO> dtoPage = intelInfoMapper.getPage(page, dto);
        if (dtoPage != null && !CollectionUtils.isEmpty(dtoPage.getRecords())) {
            dtoPage.getRecords().forEach(item -> {
                List<String> list = item.getTagNames() == null
                        ? new ArrayList<>()
                        : new ArrayList<>(Arrays.asList(item.getTagNames().split(",")));
                item.setTagNameList(list);
            });
        }
        return dtoPage;
    }

    @Override
    public Integer getTodayAddedCount() {
        return intelInfoMapper.getTodayAddedCount();
    }

    @Override
    public IntelInfoDTO getDetail(Long id) {
        IntelInfoDTO ret = intelInfoMapper.getDetail(id);
        // 获取正文附件信息
        ret.setUploadFileList(fileService.getFileList(ret.getZw()));

        // 获取标签集合
        ret.setTagIds(tagRelMapper.getTagRel(ret.getId()));

        return ret;
    }

    @Override
    public void pushAll() {
        int pageSize = 500;
        int offset = 0;

        while (true) {
            List<IntelInfoDTO> list = intelInfoMapper.queryPage(offset, pageSize);
            if (list == null || list.isEmpty()) {
                break;
            }

            List<IntelEsDocDTO> docList = list.stream()
                    .map(intelEsConvert::convert)
                    .collect(Collectors.toList());

            esDocumentService.pushBatch(docList);

            // 更新推送ES状态
            String status_success = "1";
            intelInfoMapper.updateEsStatus(list,status_success);

            if (list.size() < pageSize) {
                break;
            }
            offset++;
        }
    }

    @Override
    public void pushToEs(List<Long> ids) {
        List<IntelInfoDTO> list = intelInfoMapper.getListByIds(ids);
        if (list == null || list.isEmpty()) {
            return;
        }

        List<IntelEsDocDTO> docList = list.stream()
                .map(intelEsConvert::convert)
                .collect(Collectors.toList());

        esDocumentService.pushBatch(docList);

        // 更新推送ES状态
        String status_success = "1";
        intelInfoMapper.updateEsStatus(list,status_success);

    }
}
