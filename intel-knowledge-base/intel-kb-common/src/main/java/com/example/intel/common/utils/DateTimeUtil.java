package com.example.intel.common.utils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Objects;

/**
 * 日期时间工具类
 *
 * 推荐统一使用 java.time：
 * - LocalDate      日期：2026-03-31
 * - LocalTime      时间：21:30:45
 * - LocalDateTime  日期时间：2026-03-31 21:30:45
 */
public final class DateTimeUtil {

    private DateTimeUtil() {
        throw new IllegalStateException("Utility class");
    }

    /** 默认时区 */
    private static final ZoneId DEFAULT_ZONE_ID = ZoneId.systemDefault();

    /** 常用格式 */
    public static final String PATTERN_DATE = "yyyy-MM-dd";
    public static final String PATTERN_TIME = "HH:mm:ss";
    public static final String PATTERN_DATE_TIME = "yyyy-MM-dd HH:mm:ss";
    public static final String PATTERN_DATE_TIME_MINUTE = "yyyy-MM-dd HH:mm";
    public static final String PATTERN_DATE_COMPACT = "yyyyMMdd";
    public static final String PATTERN_DATE_TIME_COMPACT = "yyyyMMddHHmmss";

    /** 常用格式化器 */
    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATE);
    public static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_TIME);
    public static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATE_TIME);
    public static final DateTimeFormatter DATE_TIME_MINUTE_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATE_TIME_MINUTE);
    public static final DateTimeFormatter DATE_COMPACT_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATE_COMPACT);
    public static final DateTimeFormatter DATE_TIME_COMPACT_FORMATTER = DateTimeFormatter.ofPattern(PATTERN_DATE_TIME_COMPACT);

    // =========================
    // 当前时间
    // =========================

    public static LocalDate nowDate() {
        return LocalDate.now();
    }

    public static LocalDateTime nowDateTime() {
        return LocalDateTime.now();
    }

    public static String nowDateStr() {
        return format(nowDate(), DATE_FORMATTER);
    }

    public static String nowDateTimeStr() {
        return format(nowDateTime(), DATE_TIME_FORMATTER);
    }

    public static long currentTimestampMillis() {
        return System.currentTimeMillis();
    }

    public static long currentTimestampSeconds() {
        return Instant.now().getEpochSecond();
    }

    // =========================
    // 格式化
    // =========================

    public static String format(LocalDate date) {
        return format(date, DATE_FORMATTER);
    }

    public static String format(LocalDate date, String pattern) {
        if (date == null || isBlank(pattern)) {
            return null;
        }
        return date.format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String format(LocalDate date, DateTimeFormatter formatter) {
        if (date == null || formatter == null) {
            return null;
        }
        return date.format(formatter);
    }

    public static String format(LocalDateTime dateTime) {
        return format(dateTime, DATE_TIME_FORMATTER);
    }

    public static String format(LocalDateTime dateTime, String pattern) {
        if (dateTime == null || isBlank(pattern)) {
            return null;
        }
        return dateTime.format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String format(LocalDateTime dateTime, DateTimeFormatter formatter) {
        if (dateTime == null || formatter == null) {
            return null;
        }
        return dateTime.format(formatter);
    }

    public static String format(Date date, String pattern) {
        if (date == null || isBlank(pattern)) {
            return null;
        }
        return format(toLocalDateTime(date), pattern);
    }

    // =========================
    // 解析
    // =========================

    public static LocalDate parseDate(String text) {
        return parseDate(text, DATE_FORMATTER);
    }

    public static LocalDate parseDate(String text, String pattern) {
        if (isBlank(text) || isBlank(pattern)) {
            return null;
        }
        return parseDate(text, DateTimeFormatter.ofPattern(pattern));
    }

    public static LocalDate parseDate(String text, DateTimeFormatter formatter) {
        if (isBlank(text) || formatter == null) {
            return null;
        }
        try {
            return LocalDate.parse(text.trim(), formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public static LocalDateTime parseDateTime(String text) {
        return parseDateTime(text, DATE_TIME_FORMATTER);
    }

    public static LocalDateTime parseDateTime(String text, String pattern) {
        if (isBlank(text) || isBlank(pattern)) {
            return null;
        }
        return parseDateTime(text, DateTimeFormatter.ofPattern(pattern));
    }

    public static LocalDateTime parseDateTime(String text, DateTimeFormatter formatter) {
        if (isBlank(text) || formatter == null) {
            return null;
        }
        try {
            return LocalDateTime.parse(text.trim(), formatter);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    // =========================
    // 日期边界
    // =========================

    public static LocalDateTime startOfDay(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.atStartOfDay();
    }

    public static LocalDateTime endOfDay(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.atTime(LocalTime.MAX);
    }

    public static LocalDateTime startOfDay(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.toLocalDate().atStartOfDay();
    }

    public static LocalDateTime endOfDay(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.toLocalDate().atTime(LocalTime.MAX);
    }

    public static LocalDate firstDayOfMonth(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.withDayOfMonth(1);
    }

    public static LocalDate lastDayOfMonth(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.withDayOfMonth(date.lengthOfMonth());
    }

    // =========================
    // 加减时间
    // =========================

    public static LocalDate plusDays(LocalDate date, long days) {
        return date == null ? null : date.plusDays(days);
    }

    public static LocalDate minusDays(LocalDate date, long days) {
        return date == null ? null : date.minusDays(days);
    }

    public static LocalDateTime plusDays(LocalDateTime dateTime, long days) {
        return dateTime == null ? null : dateTime.plusDays(days);
    }

    public static LocalDateTime minusDays(LocalDateTime dateTime, long days) {
        return dateTime == null ? null : dateTime.minusDays(days);
    }

    public static LocalDateTime plusHours(LocalDateTime dateTime, long hours) {
        return dateTime == null ? null : dateTime.plusHours(hours);
    }

    public static LocalDateTime minusHours(LocalDateTime dateTime, long hours) {
        return dateTime == null ? null : dateTime.minusHours(hours);
    }

    public static LocalDateTime plusMinutes(LocalDateTime dateTime, long minutes) {
        return dateTime == null ? null : dateTime.plusMinutes(minutes);
    }

    public static LocalDateTime minusMinutes(LocalDateTime dateTime, long minutes) {
        return dateTime == null ? null : dateTime.minusMinutes(minutes);
    }

    // =========================
    // 比较
    // =========================

    public static boolean isBefore(LocalDateTime a, LocalDateTime b) {
        return a != null && b != null && a.isBefore(b);
    }

    public static boolean isAfter(LocalDateTime a, LocalDateTime b) {
        return a != null && b != null && a.isAfter(b);
    }

    public static boolean isEqual(LocalDateTime a, LocalDateTime b) {
        return Objects.equals(a, b);
    }

    public static boolean isBetween(LocalDateTime target, LocalDateTime start, LocalDateTime end) {
        if (target == null || start == null || end == null) {
            return false;
        }
        return !target.isBefore(start) && !target.isAfter(end);
    }

    // =========================
    // 时间戳转换
    // =========================

    public static LocalDateTime fromTimestampMillis(Long millis) {
        if (millis == null) {
            return null;
        }
        return Instant.ofEpochMilli(millis).atZone(DEFAULT_ZONE_ID).toLocalDateTime();
    }

    public static LocalDateTime fromTimestampSeconds(Long seconds) {
        if (seconds == null) {
            return null;
        }
        return LocalDateTime.ofEpochSecond(seconds, 0, ZoneOffset.ofHours(8));
    }

    public static long toTimestampMillis(LocalDateTime dateTime) {
        if (dateTime == null) {
            return 0L;
        }
        return dateTime.atZone(DEFAULT_ZONE_ID).toInstant().toEpochMilli();
    }

    public static long toTimestampSeconds(LocalDateTime dateTime) {
        if (dateTime == null) {
            return 0L;
        }
        return dateTime.atZone(DEFAULT_ZONE_ID).toInstant().getEpochSecond();
    }

    // =========================
    // Date 互转
    // =========================

    public static Date toDate(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        Instant instant = dateTime.atZone(DEFAULT_ZONE_ID).toInstant();
        return Date.from(instant);
    }

    public static Date toDate(LocalDate date) {
        if (date == null) {
            return null;
        }
        Instant instant = date.atStartOfDay(DEFAULT_ZONE_ID).toInstant();
        return Date.from(instant);
    }

    public static LocalDateTime toLocalDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(DEFAULT_ZONE_ID).toLocalDateTime();
    }

    public static LocalDate toLocalDate(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(DEFAULT_ZONE_ID).toLocalDate();
    }

    // =========================
    // 常用字符串转边界时间
    // =========================

    public static LocalDateTime parseDateStart(String dateStr) {
        LocalDate date = parseDate(dateStr);
        return date == null ? null : startOfDay(date);
    }

    public static LocalDateTime parseDateEnd(String dateStr) {
        LocalDate date = parseDate(dateStr);
        return date == null ? null : endOfDay(date);
    }

    // =========================
    // 私有方法
    // =========================

    private static boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }
}
