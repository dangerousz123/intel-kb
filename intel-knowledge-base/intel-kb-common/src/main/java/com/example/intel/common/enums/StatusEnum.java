package com.example.intel.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum StatusEnum {
    VALID("1", "有效"),
    INVALID("0", "无效");

    private final String code;
    private final String name;

    public static StatusEnum getByCode(String code) {
        if (code == null) {
            return null;
        }
        for (StatusEnum item : values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }
        return null;
    }

    public static String getNameByCode(String code) {
        StatusEnum statusEnum = getByCode(code);
        return statusEnum == null ? "" : statusEnum.getName();
    }

}
