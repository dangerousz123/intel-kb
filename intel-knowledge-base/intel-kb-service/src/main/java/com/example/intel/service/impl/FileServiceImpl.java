package com.example.intel.service.impl;

import com.example.intel.common.config.FileStorageProperties;
import com.example.intel.common.dto.file.FileDownloadDTO;
import com.example.intel.common.dto.file.UploadFileVO;
import com.example.intel.common.enums.StatusEnum;
import com.example.intel.common.exception.BusinessException;
import com.example.intel.dao.entity.XtFjys;
import com.example.intel.dao.mapper.XtFjysMapper;
import com.example.intel.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService {
    @Autowired
    private XtFjysMapper xtFjysMapper;
    @Autowired
    private FileStorageProperties fileStorageProperties;

    @Override
    public UploadFileVO upload(String originalFilename, InputStream inputStream, long size, String tableName, String fjbs) {
        if (!StringUtils.hasText(originalFilename)) {
            throw new BusinessException("上传文件名不能为空");
        }
        if (inputStream == null) {
            throw new BusinessException("上传文件流不能为空");
        }

        String ext = getFileExt(originalFilename);
        checkFileExt(ext);

        // fjbs为空 -> 生成新的fjbs
        if (StringUtils.isEmpty(fjbs)) {
            fjbs = UUID.randomUUID().toString().replace("-", "");
        }

        String newFileName = buildNewFileName(ext);

        LocalDate now = LocalDate.now();
        Path relativePath = Paths.get(
                "intel",
                String.valueOf(now.getYear()),
                String.format("%02d", now.getMonthValue()),
                String.format("%02d", now.getDayOfMonth()),
                newFileName
        );
        String dbRelativePath = String.join("/",
                "intel",
                String.valueOf(now.getYear()),
                String.format("%02d", now.getMonthValue()),
                String.format("%02d", now.getDayOfMonth()),
                newFileName
        );

        Path basePath = Paths.get(fileStorageProperties.getBasePath());
        Path targetPath = basePath.resolve(relativePath);

        try {
            Files.createDirectories(targetPath.getParent());

            try (InputStream in = inputStream) {
                Files.copy(in, targetPath, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            throw new BusinessException("文件保存失败");
        }

        XtFjys xtFjys = new XtFjys();
        xtFjys.setFileName(originalFilename)
                .setFileExt(ext)
                .setFileSize(size)
                .setFilePath(dbRelativePath)
                .setFileNewName(newFileName)
                .setStatus(StatusEnum.INVALID.getCode())
                .setCreateTime(LocalDateTime.now())
                .setUpdateTime(LocalDateTime.now())
                .setFjbs(fjbs)
                .setTableName(tableName);

        int insert = xtFjysMapper.insert(xtFjys);
        if (insert <= 0) {
            deleteQuietly(targetPath);
            throw new BusinessException("附件信息保存失败");
        }

        UploadFileVO vo = new UploadFileVO();
        vo.setId(xtFjys.getId())
                .setFjbs(fjbs)
                .setFileName(originalFilename)
                .setFileNewName(newFileName)
                .setFilePath(dbRelativePath)
                .setFileSize(size);

        return vo;
    }

    @Override
    public void updateAttachmentStatusToFormal(List<String> attachmentIdList, String fjbs) {
        if (CollectionUtils.isEmpty(attachmentIdList) || StringUtils.isEmpty(fjbs)) {
            return;
        }
        // 非当前file集合,改成无效
        xtFjysMapper.updateAttachmentStatusToInvalid(attachmentIdList,fjbs);
        // 当前file集合,改成有效
        xtFjysMapper.updateAttachmentStatusToFormal(attachmentIdList,fjbs);
    }

    @Override
    public List<UploadFileVO> getFileList(String fjbs) {
        List<XtFjys> fileList = xtFjysMapper.selectByfjbs(fjbs);
        List<UploadFileVO> uploadFileVOList = new ArrayList<>();
        fileList.forEach(file -> {
            UploadFileVO uploadFileVO = new UploadFileVO();
            uploadFileVO.setId(file.getId())
                    .setFjbs(file.getFjbs())
                    .setFileName(file.getFileName())
                    .setFileNewName(file.getFileNewName())
                    .setFileSize(file.getFileSize());
            uploadFileVOList.add(uploadFileVO);
        });
        return uploadFileVOList;
    }

    @Override
    public FileDownloadDTO getDownloadFile(Long id) {
        XtFjys file = xtFjysMapper.selectById(id);
        if (file == null) {
            throw new BusinessException("附件不存在");
        }

        Path fullPath = Paths.get(fileStorageProperties.getBasePath()).resolve(file.getFilePath());
        if (!Files.exists(fullPath) || !Files.isRegularFile(fullPath)) {
            throw new BusinessException("附件文件不存在");
        }

        return new FileDownloadDTO()
                .setFileName(file.getFileName())
                .setFullFilePath(fullPath.toString());
    }

    private String buildNewFileName(String ext) {
        String timeStr = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
        String uuid = UUID.randomUUID().toString().replace("-", "");
        if (StringUtils.hasText(ext)) {
            return timeStr + "_" + uuid + "." + ext;
        }
        return timeStr + "_" + uuid;
    }

    private String getFileExt(String fileName) {
        int index = fileName.lastIndexOf(".");
        if (index < 0 || index == fileName.length() - 1) {
            return "";
        }
        return fileName.substring(index + 1).toLowerCase();
    }

    private void checkFileExt(String ext) {
        if (!StringUtils.hasText(ext)) {
            throw new BusinessException("文件后缀不能为空");
        }
        if (!("pdf".equals(ext)
                || "doc".equals(ext)
                || "docx".equals(ext)
                || "txt".equals(ext))) {
            throw new BusinessException("仅支持上传 pdf、doc、docx、txt 文件");
        }
    }

    private void deleteQuietly(Path path) {
        try {
            Files.deleteIfExists(path);
        } catch (IOException ignored) {
        }
    }
}
