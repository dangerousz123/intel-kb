package com.example.intel.es.dto;

import com.example.intel.common.config.FileStorageProperties;
import com.example.intel.common.dto.info.IntelInfoDTO;
import com.example.intel.common.utils.DocxUtil;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class IntelEsConvert {
    @Autowired
    private FileStorageProperties fileStorageProperties;

    public IntelEsDocDTO convert(IntelInfoDTO intelInfo) {
        IntelEsDocDTO intelEsDocDTO = new IntelEsDocDTO();
        intelEsDocDTO.setId(intelInfo.getId());
        intelEsDocDTO.setIntelId(intelInfo.getIntelId());
        intelEsDocDTO.setTitle(intelInfo.getTitle());
        intelEsDocDTO.setSummary(intelInfo.getSummary());
        // 通过zw 获取 正文内容
        Path path = Paths.get(fileStorageProperties.getBasePath(), intelInfo.getFilePath());
        intelEsDocDTO.setZwnr(DocxUtil.readDocxText(path.toString()));

        intelEsDocDTO.setSourceId(intelInfo.getSourceId());
        intelEsDocDTO.setSourceName(intelInfo.getSourceName());
        intelEsDocDTO.setAuthor(intelInfo.getAuthor());
        intelEsDocDTO.setRegion(intelInfo.getRegion());
        intelEsDocDTO.setPublishTime(intelInfo.getPublishTime());
        intelEsDocDTO.setStatus(intelInfo.getStatus());
        // 获取tagIds
        if (StringUtils.isNotEmpty(intelInfo.getTagIdsStr())){
            List<Long> tagIds = Arrays.stream(intelInfo.getTagIdsStr().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(Long::valueOf)
                    .collect(Collectors.toList());
            intelEsDocDTO.setTagIds(tagIds);
        }
        // 获取tagNames
        if (intelInfo.getTagNames() != null) {
            intelEsDocDTO.setTagNames(Arrays.asList(intelInfo.getTagNames().split(",")));
        }
        return intelEsDocDTO;
    }
}
