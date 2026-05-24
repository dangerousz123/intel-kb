package com.example.intel.common.dto.tag;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class TagBatchDeleteParamDTO {
    @NotEmpty(message = "未选择需要删除的数据")
    private List<Long> ids;
}
