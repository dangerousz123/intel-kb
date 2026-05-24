package com.example.intel.common.dto.tag;

import com.example.intel.common.dto.PageDTO;
import lombok.Data;

@Data
public class TagPageSearchDTO extends PageDTO {
    private String tagCode;
    private String tagName;
    private String tagType;
    private String status;
}
