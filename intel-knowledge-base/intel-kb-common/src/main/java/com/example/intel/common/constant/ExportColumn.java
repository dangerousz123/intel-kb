package com.example.intel.common.constant;

import java.util.function.Function;

public class ExportColumn<T> {

    private final String header;
    private final int width;
    private final Function<T, Object> valueFunction;

    public ExportColumn(String header, int width, Function<T, Object> valueFunction) {
        this.header = header;
        this.width = width;
        this.valueFunction = valueFunction;
    }

    public String getHeader() {
        return header;
    }

    public int getWidth() {
        return width;
    }

    public Function<T, Object> getValueFunction() {
        return valueFunction;
    }
}
