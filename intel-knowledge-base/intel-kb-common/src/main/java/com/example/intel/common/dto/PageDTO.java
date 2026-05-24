package com.example.intel.common.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class PageDTO {
    private int pageNum = 1;
    private int pageSize = 10;
}
