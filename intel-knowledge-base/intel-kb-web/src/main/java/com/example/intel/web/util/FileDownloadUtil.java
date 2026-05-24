package com.example.intel.web.util;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.util.StringUtils;

import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class FileDownloadUtil {

    private static final int BUFFER_SIZE = 8192;

    private FileDownloadUtil() {
    }

    /**
     * 下载本地文件
     */
    public static void downloadFile(HttpServletResponse response, File file, String downloadFileName) {
        if (file == null || !file.exists() || !file.isFile()) {
            throw new RuntimeException("下载文件不存在");
        }

        String finalFileName = StringUtils.hasText(downloadFileName) ? downloadFileName : file.getName();

        try (InputStream inputStream = new BufferedInputStream(new FileInputStream(file))) {
            String contentType = Files.probeContentType(file.toPath());
            if (!StringUtils.hasText(contentType)) {
                contentType = "application/octet-stream";
            }

            setDownloadHeader(response, finalFileName, contentType, file.length());
            writeToResponse(inputStream, response);
        } catch (Exception e) {
            throw new RuntimeException("文件下载失败: " + e.getMessage(), e);
        }
    }

    /**
     * 下载输入流
     */
    public static void downloadStream(HttpServletResponse response,
                                      InputStream inputStream,
                                      String downloadFileName,
                                      String contentType,
                                      Long contentLength) {
        if (inputStream == null) {
            throw new RuntimeException("下载流不能为空");
        }

        try (InputStream in = new BufferedInputStream(inputStream)) {
            if (!StringUtils.hasText(contentType)) {
                contentType = "application/octet-stream";
            }

            setDownloadHeader(response, downloadFileName, contentType, contentLength);
            writeToResponse(in, response);
        } catch (Exception e) {
            throw new RuntimeException("文件下载失败: " + e.getMessage(), e);
        }
    }

    /**
     * 下载字节数组
     */
    public static void downloadBytes(HttpServletResponse response,
                                     byte[] bytes,
                                     String downloadFileName,
                                     String contentType) {
        if (bytes == null || bytes.length == 0) {
            throw new RuntimeException("下载内容不能为空");
        }

        try (InputStream inputStream = new ByteArrayInputStream(bytes)) {
            if (!StringUtils.hasText(contentType)) {
                contentType = "application/octet-stream";
            }

            setDownloadHeader(response, downloadFileName, contentType, (long) bytes.length);
            writeToResponse(inputStream, response);
        } catch (Exception e) {
            throw new RuntimeException("文件下载失败: " + e.getMessage(), e);
        }
    }

    /**
     * 设置下载响应头
     */
    public static void setDownloadHeader(HttpServletResponse response,
                                         String fileName,
                                         String contentType,
                                         Long contentLength) throws UnsupportedEncodingException {
        String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");

        response.reset();
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType(contentType);

        // 兼容大多数浏览器的中文文件名下载
        response.setHeader("Content-Disposition",
                "attachment; filename=\"" + encodedFileName + "\"; filename*=UTF-8''" + encodedFileName);

        response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");

        if (contentLength != null && contentLength >= 0) {
            response.setContentLengthLong(contentLength);
        }
    }

    /**
     * 将流写入响应
     */
    private static void writeToResponse(InputStream inputStream, HttpServletResponse response) throws IOException {
        try (OutputStream outputStream = new BufferedOutputStream(response.getOutputStream())) {
            byte[] buffer = new byte[BUFFER_SIZE];
            int len;
            while ((len = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, len);
            }
            outputStream.flush();
        }
    }
}
