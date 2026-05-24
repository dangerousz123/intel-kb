package com.example.intel.common.utils;

import com.example.intel.common.constant.ExportColumn;
import com.example.intel.common.exception.BusinessException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.util.CollectionUtils;

import java.io.ByteArrayOutputStream;
import java.util.List;

public class ExcelExportUtil {

    private ExcelExportUtil() {
    }

    public static <T> byte[] export(String sheetName, List<ExportColumn<T>> columns, List<T> dataList) {
        try (SXSSFWorkbook workbook = new SXSSFWorkbook(100);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet(sheetName);

            // 设置列宽
            for (int i = 0; i < columns.size(); i++) {
                sheet.setColumnWidth(i, columns.get(i).getWidth() * 256);
            }

            CellStyle headerStyle = buildHeaderStyle(workbook);
            CellStyle cellStyle = buildCellStyle(workbook);

            // 表头
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < columns.size(); i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns.get(i).getHeader());
                cell.setCellStyle(headerStyle);
            }

            // 数据
            if (!CollectionUtils.isEmpty(dataList)) {
                for (int i = 0; i < dataList.size(); i++) {
                    Row row = sheet.createRow(i + 1);
                    T item = dataList.get(i);

                    for (int j = 0; j < columns.size(); j++) {
                        Object value = columns.get(j).getValueFunction().apply(item);
                        Cell cell = row.createCell(j);
                        cell.setCellValue(value == null ? "" : String.valueOf(value));
                        cell.setCellStyle(cellStyle);
                    }
                }
            }

            workbook.write(out);
            out.flush();
            return out.toByteArray();
        } catch (Exception e) {
            throw new BusinessException("Excel导出失败");
        }
    }

    private static CellStyle buildHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();

        Font font = workbook.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 11);
        style.setFont(font);

        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);

        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);

        return style;
    }

    private static CellStyle buildCellStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();

        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(true);

        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);

        return style;
    }
}