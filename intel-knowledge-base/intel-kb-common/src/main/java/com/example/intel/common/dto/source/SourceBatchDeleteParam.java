package com.example.intel.common.dto.source;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class SourceBatchDeleteParam {
    @NotEmpty(message = "未选择需要删除的数据")
    private List<Long> ids;
}
